package com.kc.benefit.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.kc.benefit.common.enums.CommonStatus;
import com.kc.benefit.common.enums.RecordStatus;
import com.kc.benefit.common.exception.BusinessException;
import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.ResultCode;
import com.kc.benefit.dto.*;
import com.kc.benefit.entity.*;
import com.kc.benefit.mapper.*;
import com.kc.benefit.service.VerifyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 核销服务实现
 */
@Slf4j
@Service
public class VerifyServiceImpl implements VerifyService {
    
    @Autowired
    private VerifierMapper verifierMapper;
    
    @Autowired
    private VerifierStoreRelMapper verifierStoreRelMapper;
    
    @Autowired
    private ReceiveRecordMapper receiveRecordMapper;
    
    @Autowired
    private ReceiveRecordSnapshotMapper snapshotMapper;
    
    @Autowired
    private FixedCodeRecordMapper fixedCodeRecordMapper;
    
    @Autowired
    private ProductStockMapper productStockMapper;
    
    @Autowired
    private ProductUsageRuleMapper productUsageRuleMapper;
    
    @Autowired
    private ProductStoreRelMapper productStoreRelMapper;
    
    @Autowired
    private MerchantStoreMapper storeMapper;
    
    @Autowired
    private HolidayMapper holidayMapper;
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public VerifyResponseVO verify(String verifierPhone, VerifyRequest request) {
        // 查询核销员（带状态过滤）
        Verifier verifier = verifierMapper.selectByPhoneAndStatus(verifierPhone, CommonStatus.ENABLED.getCode());
        if (verifier == null) {
            throw new BusinessException(ResultCode.VERIFIER_NO_PERMISSION);
        }
        
        // 校验核销员门店权限（使用Mapper计数查询）
        int permissionCount = verifierStoreRelMapper.countByVerifierAndStore(verifier.getId(), request.getStoreId());
        if (permissionCount == 0) {
            throw new BusinessException(ResultCode.VERIFIER_NO_PERMISSION, "您没有该门店的核销权限");
        }
        
        // 查询领取记录
        ReceiveRecord record = findRecordByCode(request.getCodeNo());
        if (record == null) {
            throw new BusinessException(ResultCode.CODE_NOT_FOUND);
        }
        
        // 校验状态
        if (RecordStatus.USED.getCode().equals(record.getStatus())) {
            throw new BusinessException(ResultCode.CODE_ALREADY_USED);
        }
        if (RecordStatus.EXPIRED.getCode().equals(record.getStatus())) {
            throw new BusinessException(ResultCode.CODE_ALREADY_EXPIRED);
        }
        
        // 校验有效期
        if (LocalDateTime.now().isAfter(record.getValidityEndTime())) {
            throw new BusinessException(ResultCode.VALIDITY_EXPIRED);
        }
        
        // 查询使用规则并校验
        ProductUsageRule rule = productUsageRuleMapper.selectByProductId(record.getProductId());
        checkUnavailableDate(rule);
        
        // 校验适用门店
        checkApplicableStore(record.getProductId(), request.getStoreId());
        
        // 执行核销
        record.setStatus(RecordStatus.USED.getCode());
        record.setVerifyTime(LocalDateTime.now());
        record.setVerifierId(verifier.getId());
        record.setStoreId(request.getStoreId());
        receiveRecordMapper.updateVerify(record);
        
        // 更新快照
        MerchantStore store = storeMapper.selectById(request.getStoreId());
        snapshotMapper.updateVerifyInfo(record.getId(), verifier.getName(), store != null ? store.getName() : null);
        
        // 更新已核销数量
        productStockMapper.increaseVerifiedCount(record.getProductId());
        
        // 构建响应
        ReceiveRecordSnapshot snapshot = snapshotMapper.selectByRecordId(record.getId());
        return buildVerifyResponse(record, snapshot, verifier.getName(), store != null ? store.getName() : null);
    }
    
    @Override
    public VerifierVO checkVerifier(String phone) {
        Verifier verifier = verifierMapper.selectByPhoneAndStatus(phone, CommonStatus.ENABLED.getCode());
        
        if (verifier == null) {
            return null;
        }
        
        VerifierVO vo = new VerifierVO();
        BeanUtils.copyProperties(verifier, vo);
        
        // 查询关联门店
        List<MerchantStore> stores = storeMapper.selectByVerifierId(verifier.getId());
        
        if (CollUtil.isNotEmpty(stores)) {
            List<StoreVO> storeVOs = stores.stream()
                    .map(s -> {
                        StoreVO storeVO = new StoreVO();
                        BeanUtils.copyProperties(s, storeVO);
                        return storeVO;
                    })
                    .collect(Collectors.toList());
            vo.setStores(storeVOs);
        } else {
            vo.setStores(Collections.emptyList());
        }
        
        return vo;
    }
    
    @Override
    public PageResult<ReceiveRecordVO> queryVerifierRecords(Long verifierId, VerifierRecordQueryRequest request) {
        LocalDateTime startTime = null;
        if ("month".equals(request.getTimeRange())) {
            startTime = LocalDateTime.now().with(TemporalAdjusters.firstDayOfMonth()).with(LocalTime.MIN);
        } else if ("halfYear".equals(request.getTimeRange())) {
            startTime = LocalDateTime.now().minusMonths(6);
        }
        
        // 使用Mapper进行条件查询
        List<ReceiveRecord> list = receiveRecordMapper.selectByVerifierAndTime(
                verifierId, RecordStatus.USED.getCode(), startTime);
        
        // 手动分页
        int total = list.size();
        int start = (request.getPageNum() - 1) * request.getPageSize();
        int end = Math.min(start + request.getPageSize(), total);
        
        List<ReceiveRecordVO> voList = list.subList(start, end).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of((long) request.getPageNum(), (long) request.getPageSize(), (long) total, voList);
    }
    
    /**
     * 根据券码查找记录
     */
    private ReceiveRecord findRecordByCode(String codeNo) {
        // 先按券码编号查询
        ReceiveRecord record = receiveRecordMapper.selectByCodeNo(codeNo);
        
        if (record != null) {
            return record;
        }
        
        // 如果没找到，尝试按固定核销码查询
        List<FixedCodeRecord> fixedCodeRecords = fixedCodeRecordMapper.selectUnverifiedByFixedCode(codeNo);
        
        if (CollUtil.isNotEmpty(fixedCodeRecords)) {
            return receiveRecordMapper.selectById(fixedCodeRecords.get(0).getRecordId());
        }
        
        return null;
    }
    
    /**
     * 校验不可用日期
     */
    private void checkUnavailableDate(ProductUsageRule rule) {
        if (rule == null || StrUtil.isBlank(rule.getUnavailableType())) {
            return;
        }
        
        LocalDateTime now = LocalDateTime.now();
        String[] types = rule.getUnavailableType().split(",");
        
        for (String type : types) {
            if ("WEEKEND".equals(type.trim())) {
                DayOfWeek dayOfWeek = now.getDayOfWeek();
                if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                    throw new BusinessException(ResultCode.WEEKEND_UNAVAILABLE);
                }
            } else if ("HOLIDAY".equals(type.trim()) && StrUtil.isNotBlank(rule.getUnavailableHolidayIds())) {
                LocalDate today = now.toLocalDate();
                List<String> holidayIds = List.of(rule.getUnavailableHolidayIds().split(","));
                for (String holidayId : holidayIds) {
                    Holiday holiday = holidayMapper.selectById(Long.parseLong(holidayId.trim()));
                    if (holiday != null && holiday.getStatus().equals(CommonStatus.ENABLED.getCode())) {
                        if (!today.isBefore(holiday.getStartDate()) && !today.isAfter(holiday.getEndDate())) {
                            throw new BusinessException(ResultCode.HOLIDAY_UNAVAILABLE, 
                                    "节假日不可用: " + holiday.getName());
                        }
                    }
                }
            }
        }
    }
    
    /**
     * 校验适用门店
     */
    private void checkApplicableStore(Long productId, Long storeId) {
        ProductStoreRel rel = productStoreRelMapper.selectByProductAndStore(productId, storeId);
        if (rel == null) {
            throw new BusinessException(ResultCode.STORE_NOT_APPLICABLE);
        }
    }
    
    /**
     * 构建核销响应
     */
    private VerifyResponseVO buildVerifyResponse(ReceiveRecord record, ReceiveRecordSnapshot snapshot, 
                                                   String verifierName, String storeName) {
        VerifyResponseVO vo = new VerifyResponseVO();
        vo.setRecordId(record.getId());
        vo.setCodeNo(record.getCodeNo());
        vo.setVerifyTime(record.getVerifyTime());
        
        if (snapshot != null) {
            vo.setProductName(snapshot.getProductNameZh());
            vo.setMerchantName(snapshot.getMerchantNameZh());
            vo.setFaceValue(snapshot.getFaceValueRmb());
        }
        
        // 脱敏手机号
        String phone = record.getMemberPhone();
        if (phone != null && phone.length() >= 7) {
            vo.setMemberPhone(phone.substring(0, 3) + "****" + phone.substring(phone.length() - 4));
        } else {
            vo.setMemberPhone(phone);
        }
        
        return vo;
    }
    
    /**
     * 转换VO
     */
    private ReceiveRecordVO convertToVO(ReceiveRecord record) {
        ReceiveRecordVO vo = new ReceiveRecordVO();
        BeanUtils.copyProperties(record, vo);
        
        ReceiveRecordSnapshot snapshot = snapshotMapper.selectByRecordId(record.getId());
        if (snapshot != null) {
            vo.setProductNo(snapshot.getProductNo());
            vo.setProductNameZh(snapshot.getProductNameZh());
            vo.setProductNameHk(snapshot.getProductNameHk());
            vo.setMerchantNameZh(snapshot.getMerchantNameZh());
            vo.setMerchantNameHk(snapshot.getMerchantNameHk());
            vo.setCategory(snapshot.getCategory());
            vo.setRegion(snapshot.getRegion());
            vo.setFaceValueRmb(snapshot.getFaceValueRmb());
            vo.setFaceValueHkd(snapshot.getFaceValueHkd());
            vo.setVerifierName(snapshot.getVerifierName());
            vo.setStoreName(snapshot.getStoreName());
        }
        
        return vo;
    }
}

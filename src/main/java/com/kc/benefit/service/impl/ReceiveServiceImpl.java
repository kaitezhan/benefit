package com.kc.benefit.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.kc.benefit.common.enums.CodeType;
import com.kc.benefit.common.enums.CommonStatus;
import com.kc.benefit.common.enums.ProductStatus;
import com.kc.benefit.common.enums.RecordStatus;
import com.kc.benefit.common.exception.BusinessException;
import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.ResultCode;
import com.kc.benefit.common.utils.NoGenerator;
import com.kc.benefit.dto.*;
import com.kc.benefit.entity.*;
import com.kc.benefit.mapper.*;
import com.kc.benefit.service.ReceiveService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 领取服务实现
 */
@Slf4j
@Service
public class ReceiveServiceImpl implements ReceiveService {
    
    @Autowired
    private ProductMapper productMapper;
    
    @Autowired
    private ProductStockMapper productStockMapper;
    
    @Autowired
    private ProductUsageRuleMapper productUsageRuleMapper;
    
    @Autowired
    private ProductStoreRelMapper productStoreRelMapper;
    
    @Autowired
    private ProductPriceMapper productPriceMapper;
    
    @Autowired
    private ReceiveRecordMapper receiveRecordMapper;
    
    @Autowired
    private ReceiveRecordSnapshotMapper snapshotMapper;
    
    @Autowired
    private FixedCodeRecordMapper fixedCodeRecordMapper;
    
    @Autowired
    private MerchantMapper merchantMapper;
    
    @Autowired
    private MerchantStoreMapper storeMapper;
    
    @Autowired
    private HolidayMapper holidayMapper;
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ReceiveResponseVO receive(Long productId, String memberPhone, ReceiveRequest request) {
        // 查询商品
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "商品不存在");
        }
        
        // 校验商品状态
        if (!ProductStatus.ON_SHELF.getCode().equals(product.getStatus())) {
            throw new BusinessException(ResultCode.PRODUCT_NOT_ON_SHELF);
        }
        
        // 查询库存
        ProductStock stock = productStockMapper.selectByProductId(productId);
        if (stock == null || stock.getRemainStock() <= 0) {
            throw new BusinessException(ResultCode.STOCK_NOT_ENOUGH);
        }
        
        // 校验限领
        checkReceiveLimit(productId, memberPhone, stock);
        
        // 根据券码类型处理
        if (CodeType.FIXED.getCode().equals(request.getReceiveType())) {
            return receiveFixedCode(product, stock, memberPhone, request);
        } else {
            return receiveAutoCode(product, stock, memberPhone);
        }
    }
    
    @Override
    public PageResult<ReceiveRecordVO> queryMyRecords(String memberPhone, MyRecordQueryRequest request) {
        // 使用Mapper进行条件查询
        List<ReceiveRecord> list = receiveRecordMapper.selectByMemberPhoneAndStatusWithPage(
                memberPhone, request.getStatus());
        
        // 手动分页
        int total = list.size();
        int start = (request.getPageNum() - 1) * request.getPageSize();
        int end = Math.min(start + request.getPageSize(), total);
        
        List<ReceiveRecordVO> voList = list.subList(start, end).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of((long) request.getPageNum(), (long) request.getPageSize(), (long) total, voList);
    }
    
    @Override
    public ReceiveRecordVO getRecordDetail(Long recordId, String memberPhone) {
        ReceiveRecord record = receiveRecordMapper.selectById(recordId);
        if (record == null || !memberPhone.equals(record.getMemberPhone())) {
            throw new BusinessException(ResultCode.NOT_FOUND, "记录不存在");
        }
        return convertToVO(record);
    }
    
    /**
     * 固定核销码领取
     */
    private ReceiveResponseVO receiveFixedCode(Product product, ProductStock stock, String memberPhone, ReceiveRequest request) {
        if (StrUtil.isBlank(request.getFixedCode()) || request.getStoreId() == null) {
            throw new BusinessException(ResultCode.VALIDATE_FAILED, "固定核销码和门店ID不能为空");
        }
        
        // 校验门店和固定码
        MerchantStore store = storeMapper.selectByFixedCode(request.getFixedCode());
        if (store == null || !store.getMerchantId().equals(product.getMerchantId()) 
                || !store.getId().equals(request.getStoreId())
                || !store.getStatus().equals(CommonStatus.ENABLED.getCode())) {
            throw new BusinessException(ResultCode.FIXED_CODE_ERROR);
        }
        
        // 查询使用规则
        ProductUsageRule rule = productUsageRuleMapper.selectByProductId(product.getId());
        
        // 校验有效期
        LocalDateTime validityEndTime = checkValidity(rule);
        
        // 校验不可用日期
        checkUnavailableDate(rule);
        
        // 校验适用门店
        checkApplicableStore(product.getId(), request.getStoreId());
        
        // 扣减库存
        int updated = productStockMapper.deductStock(product.getId(), stock.getVersion());
        if (updated == 0) {
            throw new BusinessException(ResultCode.STOCK_NOT_ENOUGH);
        }
        
        // 创建领取记录
        ReceiveRecord record = createReceiveRecord(product, memberPhone, CodeType.FIXED.getCode(), validityEndTime);
        
        // 创建固定码记录
        FixedCodeRecord fixedCodeRecord = new FixedCodeRecord();
        fixedCodeRecord.setRecordId(record.getId());
        fixedCodeRecord.setStoreId(request.getStoreId());
        fixedCodeRecord.setFixedCode(request.getFixedCode());
        fixedCodeRecord.setProductId(product.getId());
        fixedCodeRecord.setMemberPhone(memberPhone);
        fixedCodeRecord.setReceiveTime(record.getReceiveTime());
        fixedCodeRecord.setStatus(RecordStatus.USED.getCode());
        fixedCodeRecord.setVerifyTime(LocalDateTime.now());
        fixedCodeRecordMapper.insert(fixedCodeRecord);
        
        // 更新领取记录为已核销
        record.setStatus(RecordStatus.USED.getCode());
        record.setVerifyTime(LocalDateTime.now());
        record.setStoreId(request.getStoreId());
        receiveRecordMapper.updateVerify(record);
        
        // 增加已核销数量
        productStockMapper.increaseVerifiedCount(product.getId());
        
        // 创建快照
        createSnapshot(record, product);
        
        return buildResponse(record, true);
    }
    
    /**
     * 系统自动生成券码领取
     */
    private ReceiveResponseVO receiveAutoCode(Product product, ProductStock stock, String memberPhone) {
        // 查询使用规则
        ProductUsageRule rule = productUsageRuleMapper.selectByProductId(product.getId());
        
        // 校验有效期
        LocalDateTime validityEndTime = checkValidity(rule);
        
        // 扣减库存
        int updated = productStockMapper.deductStock(product.getId(), stock.getVersion());
        if (updated == 0) {
            throw new BusinessException(ResultCode.STOCK_NOT_ENOUGH);
        }
        
        // 创建领取记录
        ReceiveRecord record = createReceiveRecord(product, memberPhone, CodeType.AUTO.getCode(), validityEndTime);
        
        // 创建快照
        createSnapshot(record, product);
        
        return buildResponse(record, false);
    }
    
    /**
     * 校验限领
     */
    private void checkReceiveLimit(Long productId, String memberPhone, ProductStock stock) {
        // 每人限领
        if (stock.getLimitPerUser() > 0) {
            Long total = receiveRecordMapper.countByProductAndPhone(productId, memberPhone);
            if (total >= stock.getLimitPerUser()) {
                throw new BusinessException(ResultCode.LIMIT_PER_USER_EXCEEDED, 
                        "每人限领" + stock.getLimitPerUser() + "张");
            }
        }
        
        // 每人每天限领
        if (stock.getLimitPerDay() > 0) {
            Long todayCount = receiveRecordMapper.countTodayByProductAndPhone(productId, memberPhone);
            if (todayCount >= stock.getLimitPerDay()) {
                throw new BusinessException(ResultCode.LIMIT_PER_DAY_EXCEEDED,
                        "每人每天限领" + stock.getLimitPerDay() + "张");
            }
        }
        
        // 每人每月限领
        if (stock.getLimitPerMonth() > 0) {
            LocalDateTime monthStart = LocalDateTime.now().with(TemporalAdjusters.firstDayOfMonth()).with(LocalTime.MIN);
            LocalDateTime monthEnd = LocalDateTime.now().with(TemporalAdjusters.lastDayOfMonth()).with(LocalTime.MAX);
            Long monthCount = receiveRecordMapper.countByProductAndPhoneAndTimeRange(
                    productId, memberPhone, monthStart, monthEnd);
            if (monthCount >= stock.getLimitPerMonth()) {
                throw new BusinessException(ResultCode.LIMIT_PER_MONTH_EXCEEDED,
                        "每人每月限领" + stock.getLimitPerMonth() + "张");
            }
        }
    }
    
    /**
     * 校验有效期
     */
    private LocalDateTime checkValidity(ProductUsageRule rule) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime validityEndTime;
        
        if (rule == null || "DAYS".equals(rule.getValidityType())) {
            // 按天数
            int days = rule != null && rule.getValidityDays() != null ? rule.getValidityDays() : 30;
            validityEndTime = now.plusDays(days).withHour(23).withMinute(59).withSecond(59);
        } else {
            // 按日期段
            if (rule.getValidityEndDate() != null) {
                validityEndTime = rule.getValidityEndDate().atTime(23, 59, 59);
                if (now.toLocalDate().isAfter(rule.getValidityEndDate())) {
                    throw new BusinessException(ResultCode.VALIDITY_EXPIRED);
                }
            } else {
                validityEndTime = now.plusDays(30).withHour(23).withMinute(59).withSecond(59);
            }
        }
        
        return validityEndTime;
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
                // 校验节假日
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
     * 创建领取记录
     */
    private ReceiveRecord createReceiveRecord(Product product, String memberPhone, String codeType, LocalDateTime validityEndTime) {
        ReceiveRecord record = new ReceiveRecord();
        record.setRecordNo(NoGenerator.generateRecordNo());
        record.setCodeNo(NoGenerator.generateCodeNo("CP"));
        record.setCodeType(codeType);
        record.setProductId(product.getId());
        record.setMerchantId(product.getMerchantId());
        record.setMemberPhone(memberPhone);
        record.setReceiveTime(LocalDateTime.now());
        record.setValidityEndTime(validityEndTime);
        record.setStatus(RecordStatus.UNUSED.getCode());
        receiveRecordMapper.insert(record);
        return record;
    }
    
    /**
     * 创建快照
     */
    private void createSnapshot(ReceiveRecord record, Product product) {
        Merchant merchant = merchantMapper.selectById(product.getMerchantId());
        ProductPrice priceRmb = productPriceMapper.selectByProductIdAndCurrency(product.getId(), "CNY");
        ProductPrice priceHkd = productPriceMapper.selectByProductIdAndCurrency(product.getId(), "HKD");
        
        ReceiveRecordSnapshot snapshot = new ReceiveRecordSnapshot();
        snapshot.setRecordId(record.getId());
        snapshot.setProductNo(product.getProductNo());
        snapshot.setProductNameZh(product.getNameZh());
        snapshot.setProductNameHk(product.getNameHk());
        snapshot.setMerchantNo(merchant.getMerchantNo());
        snapshot.setMerchantNameZh(merchant.getNameZh());
        snapshot.setMerchantNameHk(merchant.getNameHk());
        snapshot.setCategory(product.getCategory());
        snapshot.setRegion(product.getRegion());
        snapshot.setFaceValueRmb(priceRmb != null ? priceRmb.getFaceValue() : BigDecimal.ZERO);
        snapshot.setFaceValueHkd(priceHkd != null ? priceHkd.getFaceValue() : BigDecimal.ZERO);
        snapshotMapper.insert(snapshot);
    }
    
    /**
     * 构建响应
     */
    private ReceiveResponseVO buildResponse(ReceiveRecord record, boolean verifySuccess) {
        ReceiveResponseVO vo = new ReceiveResponseVO();
        vo.setRecordId(record.getId());
        vo.setCodeNo(record.getCodeNo());
        vo.setCodeType(record.getCodeType());
        vo.setValidityEndTime(record.getValidityEndTime());
        vo.setStatus(record.getStatus());
        vo.setVerifySuccess(verifySuccess);
        vo.setQrCodeUrl("https://example.com/qrcode/" + record.getCodeNo());
        return vo;
    }
    
    /**
     * 转换VO
     */
    private ReceiveRecordVO convertToVO(ReceiveRecord record) {
        ReceiveRecordVO vo = new ReceiveRecordVO();
        BeanUtils.copyProperties(record, vo);
        
        // 查询快照信息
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

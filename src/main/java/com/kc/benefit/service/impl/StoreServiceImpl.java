package com.kc.benefit.service.impl;

import cn.hutool.core.util.StrUtil;
import com.kc.benefit.common.enums.CommonStatus;
import com.kc.benefit.common.exception.BusinessException;
import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.ResultCode;
import com.kc.benefit.common.utils.NoGenerator;
import com.kc.benefit.dto.*;
import com.kc.benefit.entity.MerchantStore;
import com.kc.benefit.mapper.MerchantStoreMapper;
import com.kc.benefit.service.MerchantService;
import com.kc.benefit.service.StoreService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 门店服务实现
 */
@Slf4j
@Service
public class StoreServiceImpl implements StoreService {
    
    @Autowired
    private MerchantStoreMapper storeMapper;
    
    @Autowired
    private MerchantService merchantService;
    
    @Override
    public PageResult<StoreVO> queryPage(StoreQueryRequest request) {
        // 使用Mapper进行条件查询和分页
        List<MerchantStore> list = storeMapper.selectByCondition(
                request.getMerchantId(), request.getName(), request.getStatus());
        
        // 手动分页
        int total = list.size();
        int start = (request.getPageNum() - 1) * request.getPageSize();
        int end = Math.min(start + request.getPageSize(), total);
        
        List<StoreVO> voList = list.subList(start, end).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of((long) request.getPageNum(), (long) request.getPageSize(), (long) total, voList);
    }
    
    @Override
    public StoreVO getDetailById(Long id) {
        MerchantStore store = storeMapper.selectById(id);
        if (store == null) {
            throw new BusinessException(ResultCode.STORE_NOT_FOUND);
        }
        return convertToVO(store);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(StoreRequest request) {
        // 校验商家是否存在
        merchantService.getDetailById(request.getMerchantId());
        
        MerchantStore store = new MerchantStore();
        BeanUtils.copyProperties(request, store);
        store.setStoreNo(NoGenerator.generateStoreNo());
        store.setFixedCode(generateUniqueFixedCode(request.getMerchantId()));
        store.setStatus(request.getStatus() != null ? request.getStatus() : CommonStatus.ENABLED.getCode());
        storeMapper.insert(store);
        return store.getId();
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(StoreRequest request) {
        MerchantStore existStore = storeMapper.selectById(request.getId());
        if (existStore == null) {
            throw new BusinessException(ResultCode.STORE_NOT_FOUND);
        }
        BeanUtils.copyProperties(request, existStore);
        storeMapper.update(existStore);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(Long id, Integer status) {
        storeMapper.updateStatus(id, status);
    }
    
    @Override
    public List<StoreVO> listByMerchantId(Long merchantId) {
        List<MerchantStore> list = storeMapper.selectByMerchantIdAndStatus(
                merchantId, CommonStatus.ENABLED.getCode());
        return list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<StoreVO> listByIds(List<Long> storeIds) {
        if (storeIds == null || storeIds.isEmpty()) {
            return Collections.emptyList();
        }
        
        List<MerchantStore> list = storeMapper.selectByIdsAndStatus(storeIds, CommonStatus.ENABLED.getCode());
        return list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }
    
    /**
     * 生成唯一的固定核销码（同一商家下不重复）
     */
    private String generateUniqueFixedCode(Long merchantId) {
        String fixedCode;
        int maxRetry = 10;
        for (int i = 0; i < maxRetry; i++) {
            fixedCode = NoGenerator.generateFixedCode();
            if (storeMapper.countByFixedCode(fixedCode) == 0) {
                return fixedCode;
            }
        }
        throw new BusinessException("生成固定核销码失败，请重试");
    }
    
    private StoreVO convertToVO(MerchantStore store) {
        StoreVO vo = new StoreVO();
        BeanUtils.copyProperties(store, vo);
        return vo;
    }
}

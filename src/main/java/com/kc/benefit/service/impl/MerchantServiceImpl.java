package com.kc.benefit.service.impl;

import cn.hutool.core.util.StrUtil;
import com.kc.benefit.common.enums.CommonStatus;
import com.kc.benefit.common.exception.BusinessException;
import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.ResultCode;
import com.kc.benefit.common.utils.NoGenerator;
import com.kc.benefit.dto.*;
import com.kc.benefit.entity.Merchant;
import com.kc.benefit.mapper.MerchantMapper;
import com.kc.benefit.service.MerchantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 商家服务实现
 */
@Slf4j
@Service
public class MerchantServiceImpl implements MerchantService {
    
    @Autowired
    private MerchantMapper merchantMapper;
    
    @Override
    public PageResult<MerchantVO> queryPage(MerchantQueryRequest request) {
        List<Merchant> list = merchantMapper.selectByCondition(
                request.getName(), request.getCategory(), request.getRegion(), request.getStatus());
        
        // 手动分页
        int total = list.size();
        int start = (request.getPageNum() - 1) * request.getPageSize();
        int end = Math.min(start + request.getPageSize(), total);
        
        List<MerchantVO> voList = list.subList(start, end).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of((long) request.getPageNum(), (long) request.getPageSize(), (long) total, voList);
    }
    
    @Override
    public MerchantVO getDetailById(Long id) {
        Merchant merchant = merchantMapper.selectById(id);
        if (merchant == null) {
            throw new BusinessException(ResultCode.MERCHANT_NOT_FOUND);
        }
        return convertToVO(merchant);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(MerchantRequest request) {
        Merchant merchant = new Merchant();
        BeanUtils.copyProperties(request, merchant);
        merchant.setMerchantNo(NoGenerator.generateMerchantNo());
        merchant.setStatus(request.getStatus() != null ? request.getStatus() : CommonStatus.ENABLED.getCode());
        merchantMapper.insert(merchant);
        return merchant.getId();
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(MerchantRequest request) {
        Merchant existMerchant = merchantMapper.selectById(request.getId());
        if (existMerchant == null) {
            throw new BusinessException(ResultCode.MERCHANT_NOT_FOUND);
        }
        BeanUtils.copyProperties(request, existMerchant);
        merchantMapper.update(existMerchant);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(Long id, Integer status) {
        Merchant merchant = merchantMapper.selectById(id);
        if (merchant == null) {
            throw new BusinessException(ResultCode.MERCHANT_NOT_FOUND);
        }
        merchantMapper.updateStatus(id, status);
        
        if (CommonStatus.DISABLED.getCode().equals(status)) {
            log.info("商家[{}]已禁用，需要下架关联商品", id);
        }
    }
    
    @Override
    public List<MerchantVO> listEnabled() {
        List<Merchant> list = merchantMapper.selectByCondition(null, null, null, CommonStatus.ENABLED.getCode());
        return list.stream().map(this::convertToVO).collect(Collectors.toList());
    }
    
    private MerchantVO convertToVO(Merchant merchant) {
        MerchantVO vo = new MerchantVO();
        BeanUtils.copyProperties(merchant, vo);
        return vo;
    }
}

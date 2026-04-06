package com.kc.benefit.service;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.dto.*;

import java.util.List;

/**
 * 商家服务接口
 */
public interface MerchantService {
    
    /**
     * 分页查询商家列表
     */
    PageResult<MerchantVO> queryPage(MerchantQueryRequest request);
    
    /**
     * 根据ID查询商家详情（返回VO）
     */
    MerchantVO getDetailById(Long id);
    
    /**
     * 新增商家
     */
    Long create(MerchantRequest request);
    
    /**
     * 编辑商家
     */
    void update(MerchantRequest request);
    
    /**
     * 启用/禁用商家
     */
    void updateStatus(Long id, Integer status);
    
    /**
     * 查询所有启用的商家列表
     */
    List<MerchantVO> listEnabled();
}

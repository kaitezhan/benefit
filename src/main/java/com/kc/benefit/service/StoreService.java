package com.kc.benefit.service;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.dto.*;

import java.util.List;

/**
 * 门店服务接口
 */
public interface StoreService {
    
    /**
     * 分页查询门店列表
     */
    PageResult<StoreVO> queryPage(StoreQueryRequest request);
    
    /**
     * 根据ID查询门店详情（返回VO）
     */
    StoreVO getDetailById(Long id);
    
    /**
     * 新增门店
     */
    Long create(StoreRequest request);
    
    /**
     * 编辑门店
     */
    void update(StoreRequest request);
    
    /**
     * 启用/禁用门店
     */
    void updateStatus(Long id, Integer status);
    
    /**
     * 查询商家下的所有启用门店
     */
    List<StoreVO> listByMerchantId(Long merchantId);
    
    /**
     * 根据门店ID列表查询门店
     */
    List<StoreVO> listByIds(List<Long> storeIds);
}

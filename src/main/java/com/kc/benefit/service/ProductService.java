package com.kc.benefit.service;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.dto.*;

/**
 * 商品服务接口
 */
public interface ProductService {
    
    /**
     * 分页查询商品列表（后台）
     */
    PageResult<ProductVO> queryPage(ProductQueryRequest request);
    
    /**
     * 分页查询上架商品列表（小程序）
     */
    PageResult<ProductVO> queryOnShelfProducts(MiniProductQueryRequest request);
    
    /**
     * 查询商品详情
     */
    ProductDetailVO getDetail(Long id);
    
    /**
     * 新增商品
     */
    Long create(ProductRequest request);
    
    /**
     * 编辑商品
     */
    void update(ProductRequest request);
    
    /**
     * 复制商品
     */
    Long copy(Long id);
    
    /**
     * 下架商品
     */
    void offline(Long id);
    
    /**
     * 更新商品状态（定时任务调用）
     */
    void updateProductStatus();
}

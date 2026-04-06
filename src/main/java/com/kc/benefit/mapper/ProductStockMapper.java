package com.kc.benefit.mapper;

import com.kc.benefit.entity.ProductStock;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 商品库存Mapper
 */
@Mapper
public interface ProductStockMapper {

    ProductStock selectByProductId(Long productId);

    ProductStock selectById(Long id);

    int insert(ProductStock stock);

    int update(ProductStock stock);

    int deductStock(@Param("productId") Long productId, @Param("version") Integer version);

    int increaseVerifiedCount(@Param("productId") Long productId);

    int addStock(@Param("productId") Long productId, @Param("count") Integer count);
}

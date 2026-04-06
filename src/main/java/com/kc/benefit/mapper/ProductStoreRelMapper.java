package com.kc.benefit.mapper;

import com.kc.benefit.entity.ProductStoreRel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品适用门店关联Mapper
 */
@Mapper
public interface ProductStoreRelMapper {

    List<ProductStoreRel> selectByProductId(Long productId);

    ProductStoreRel selectByProductAndStore(@Param("productId") Long productId, @Param("storeId") Long storeId);

    List<Long> selectStoreIdsByProductId(Long productId);

    int insert(ProductStoreRel rel);

    int batchInsert(@Param("list") List<ProductStoreRel> rels);

    int deleteByProductId(Long productId);

    int deleteByProductAndStore(@Param("productId") Long productId, @Param("storeId") Long storeId);
}

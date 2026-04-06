package com.kc.benefit.mapper;

import com.kc.benefit.entity.ProductPrice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品价格Mapper
 */
@Mapper
public interface ProductPriceMapper {

    List<ProductPrice> selectByProductId(Long productId);

    ProductPrice selectByProductIdAndCurrency(@Param("productId") Long productId, @Param("currency") String currency);

    int insert(ProductPrice price);

    int batchInsert(@Param("list") List<ProductPrice> prices);

    int deleteByProductId(Long productId);

    int update(ProductPrice price);
}

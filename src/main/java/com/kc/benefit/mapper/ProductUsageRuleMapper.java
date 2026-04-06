package com.kc.benefit.mapper;

import com.kc.benefit.entity.ProductUsageRule;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品使用规则Mapper
 */
@Mapper
public interface ProductUsageRuleMapper {

    ProductUsageRule selectByProductId(Long productId);

    ProductUsageRule selectById(Long id);

    int insert(ProductUsageRule rule);

    int update(ProductUsageRule rule);

    int deleteByProductId(Long productId);
}

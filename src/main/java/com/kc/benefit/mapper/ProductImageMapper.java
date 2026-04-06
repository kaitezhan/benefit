package com.kc.benefit.mapper;

import com.kc.benefit.entity.ProductImage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品图片Mapper
 */
@Mapper
public interface ProductImageMapper {

    List<ProductImage> selectByProductId(Long productId);

    List<ProductImage> selectByProductIdAndLang(@Param("productId") Long productId,
                                                 @Param("lang") String lang,
                                                 @Param("imageType") String imageType);

    int insert(ProductImage image);

    int batchInsert(@Param("list") List<ProductImage> images);

    int deleteByProductId(Long productId);

    int deleteByProductIdAndLang(@Param("productId") Long productId, @Param("lang") String lang);
}

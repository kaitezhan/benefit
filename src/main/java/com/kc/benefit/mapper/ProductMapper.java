package com.kc.benefit.mapper;

import com.kc.benefit.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 商品Mapper
 */
@Mapper
public interface ProductMapper {

    Product selectById(Long id);

    Product selectByProductNo(String productNo);

    List<Product> selectAll();

    List<Product> selectOnShelf();

    List<Product> selectOnShelfWithCondition(@Param("region") String region, @Param("category") String category);

    List<Product> selectByCondition(@Param("merchantId") Long merchantId, 
                                     @Param("category") String category,
                                     @Param("region") String region, 
                                     @Param("status") Integer status,
                                     @Param("productName") String productName,
                                     @Param("productIdOrNo") String productIdOrNo,
                                     @Param("codeType") String codeType);

    List<Product> selectByStatusAndTimeRange(@Param("status") Integer status,
                                              @Param("shelfEndTimeBefore") LocalDateTime shelfEndTimeBefore,
                                              @Param("shelfStartTimeBefore") LocalDateTime shelfStartTimeBefore,
                                              @Param("shelfEndTimeAfter") LocalDateTime shelfEndTimeAfter);

    int insert(Product product);

    int update(Product product);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    int deleteById(Long id);
}

package com.kc.benefit.mapper;

import com.kc.benefit.entity.Merchant;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商家Mapper
 */
@Mapper
public interface MerchantMapper {

    Merchant selectById(Long id);

    Merchant selectByMerchantNo(String merchantNo);

    List<Merchant> selectAll();

    List<Merchant> selectByCondition(@Param("name") String name, @Param("category") String category,
                                     @Param("region") String region, @Param("status") Integer status);

    int insert(Merchant merchant);

    int update(Merchant merchant);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    int deleteById(Long id);
}

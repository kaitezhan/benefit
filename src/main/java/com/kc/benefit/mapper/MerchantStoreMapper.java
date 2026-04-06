package com.kc.benefit.mapper;

import com.kc.benefit.entity.MerchantStore;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 门店Mapper
 */
@Mapper
public interface MerchantStoreMapper {

    MerchantStore selectById(Long id);

    MerchantStore selectByStoreNo(String storeNo);

    List<MerchantStore> selectByMerchantId(Long merchantId);

    List<MerchantStore> selectByMerchantIdAndStatus(@Param("merchantId") Long merchantId, @Param("status") Integer status);

    List<MerchantStore> selectByCondition(@Param("merchantId") Long merchantId, 
                                           @Param("name") String name, 
                                           @Param("status") Integer status);

    List<MerchantStore> selectByIdsAndStatus(@Param("storeIds") List<Long> storeIds, @Param("status") Integer status);

    List<MerchantStore> selectByVerifierId(@Param("verifierId") Long verifierId);

    MerchantStore selectByFixedCode(String fixedCode);

    List<MerchantStore> selectAll();

    int insert(MerchantStore store);

    int update(MerchantStore store);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    int deleteById(Long id);

    int countByFixedCode(String fixedCode);
}

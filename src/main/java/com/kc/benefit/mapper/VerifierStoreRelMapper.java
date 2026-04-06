package com.kc.benefit.mapper;

import com.kc.benefit.entity.VerifierStoreRel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 核销员门店关联Mapper
 */
@Mapper
public interface VerifierStoreRelMapper {

    List<VerifierStoreRel> selectByVerifierId(Long verifierId);

    List<VerifierStoreRel> selectByStoreId(Long storeId);

    int countByVerifierAndStore(@Param("verifierId") Long verifierId, @Param("storeId") Long storeId);

    int insert(VerifierStoreRel rel);

    int deleteByVerifierId(Long verifierId);

    int deleteByVerifierAndStore(@Param("verifierId") Long verifierId, @Param("storeId") Long storeId);
}

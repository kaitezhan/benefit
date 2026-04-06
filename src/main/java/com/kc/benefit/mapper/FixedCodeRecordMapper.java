package com.kc.benefit.mapper;

import com.kc.benefit.entity.FixedCodeRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 固定核销码记录Mapper
 */
@Mapper
public interface FixedCodeRecordMapper {

    FixedCodeRecord selectById(Long id);

    FixedCodeRecord selectByCodeAndProduct(@Param("fixedCode") String fixedCode, @Param("productId") Long productId);

    List<FixedCodeRecord> selectUnverifiedByFixedCode(String fixedCode);

    int countUnverifiedByCodeProductPhone(@Param("fixedCode") String fixedCode, @Param("productId") Long productId,
                                          @Param("memberPhone") String memberPhone);

    int insert(FixedCodeRecord record);

    int updateVerify(FixedCodeRecord record);

    int verifyByCodeAndProductAndPhone(@Param("fixedCode") String fixedCode, @Param("productId") Long productId,
                                       @Param("memberPhone") String memberPhone, @Param("verifyTime") java.time.LocalDateTime verifyTime,
                                       @Param("verifierId") Long verifierId);
}

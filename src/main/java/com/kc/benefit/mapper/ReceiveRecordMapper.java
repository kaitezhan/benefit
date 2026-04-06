package com.kc.benefit.mapper;

import com.kc.benefit.entity.ReceiveRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 领取记录Mapper
 */
@Mapper
public interface ReceiveRecordMapper {

    ReceiveRecord selectById(Long id);

    ReceiveRecord selectByCodeNo(String codeNo);

    List<ReceiveRecord> selectUnverifiedByProductAndPhone(@Param("productId") Long productId,
                                                          @Param("memberPhone") String memberPhone);

    Long countByProductAndPhone(@Param("productId") Long productId, @Param("memberPhone") String memberPhone);

    Long countTodayByProductAndPhone(@Param("productId") Long productId, @Param("memberPhone") String memberPhone);

    Long countByProductAndPhoneAndTimeRange(@Param("productId") Long productId,
                                            @Param("memberPhone") String memberPhone,
                                            @Param("startTime") LocalDateTime startTime,
                                            @Param("endTime") LocalDateTime endTime);

    List<ReceiveRecord> selectByMemberPhone(String memberPhone);

    List<ReceiveRecord> selectByMemberPhoneAndStatus(@Param("memberPhone") String memberPhone,
                                                      @Param("status") Integer status);

    List<ReceiveRecord> selectByMemberPhoneAndStatusWithPage(@Param("memberPhone") String memberPhone,
                                                              @Param("status") Integer status);

    List<ReceiveRecord> selectByVerifierId(Long verifierId);

    List<ReceiveRecord> selectByVerifierAndTime(@Param("verifierId") Long verifierId,
                                                 @Param("status") Integer status,
                                                 @Param("startTime") LocalDateTime startTime);

    List<ReceiveRecord> selectByCondition(@Param("productId") Long productId, @Param("merchantId") Long merchantId,
                                          @Param("memberPhone") String memberPhone, @Param("status") Integer status,
                                          @Param("startTime") LocalDateTime startTime,
                                          @Param("endTime") LocalDateTime endTime);

    int insert(ReceiveRecord record);

    int updateVerify(ReceiveRecord record);

    int updateExpired();

    Long countVerifiedByVerifierAndTime(@Param("verifierId") Long verifierId,
                                        @Param("startTime") LocalDateTime startTime);
}

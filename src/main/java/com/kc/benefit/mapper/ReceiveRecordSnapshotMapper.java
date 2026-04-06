package com.kc.benefit.mapper;

import com.kc.benefit.entity.ReceiveRecordSnapshot;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 领取记录快照Mapper
 */
@Mapper
public interface ReceiveRecordSnapshotMapper {

    ReceiveRecordSnapshot selectByRecordId(Long recordId);

    int insert(ReceiveRecordSnapshot snapshot);

    int updateVerifyInfo(@Param("recordId") Long recordId, @Param("verifierName") String verifierName,
                         @Param("storeName") String storeName);
}

package com.kc.benefit.mapper;

import com.kc.benefit.entity.Verifier;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 核销员Mapper
 */
@Mapper
public interface VerifierMapper {

    Verifier selectById(Long id);

    Verifier selectByVerifierNo(String verifierNo);

    Verifier selectByPhone(String phone);

    Verifier selectByPhoneAndStatus(@Param("phone") String phone, @Param("status") Integer status);

    List<Verifier> selectAll();

    List<Verifier> selectByCondition(@Param("name") String name, @Param("phone") String phone,
                                     @Param("status") Integer status);

    int insert(Verifier verifier);

    int update(Verifier verifier);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    int deleteById(Long id);
}

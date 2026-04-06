package com.kc.benefit.mapper;

import com.kc.benefit.entity.OperationLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 操作日志Mapper
 */
@Mapper
public interface OperationLogMapper {

    OperationLog selectById(Long id);

    List<OperationLog> selectAll();

    List<OperationLog> selectByCondition(@Param("module") String module, @Param("action") String action,
                                         @Param("targetType") String targetType, @Param("targetId") Long targetId,
                                         @Param("operator") String operator);

    int insert(OperationLog log);
}

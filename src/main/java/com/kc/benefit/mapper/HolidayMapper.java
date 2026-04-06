package com.kc.benefit.mapper;

import com.kc.benefit.entity.Holiday;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * 节假日Mapper
 */
@Mapper
public interface HolidayMapper {

    Holiday selectById(Long id);

    List<Holiday> selectByYear(Integer year);

    List<Holiday> selectByYearAndStatus(@Param("year") Integer year, @Param("status") Integer status);

    List<Holiday> selectByCondition(@Param("year") Integer year, 
                                     @Param("name") String name, 
                                     @Param("status") Integer status);

    List<Holiday> selectAll();

    List<Integer> selectDistinctYears();

    List<Holiday> selectByDate(@Param("date") LocalDate date);

    int insert(Holiday holiday);

    int update(Holiday holiday);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    int deleteById(Long id);
}

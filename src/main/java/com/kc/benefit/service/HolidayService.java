package com.kc.benefit.service;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.dto.*;

import java.util.List;

/**
 * 节假日服务接口
 */
public interface HolidayService {
    
    /**
     * 分页查询节假日列表
     */
    PageResult<HolidayVO> queryPage(HolidayQueryRequest request);
    
    /**
     * 根据ID查询节假日详情
     */
    HolidayVO getDetailById(Long id);
    
    /**
     * 新增节假日
     */
    Long create(HolidayRequest request);
    
    /**
     * 编辑节假日
     */
    void update(HolidayRequest request);
    
    /**
     * 启用/禁用节假日
     */
    void updateStatus(Long id, Integer status);
    
    /**
     * 查询所有启用的节假日（按年份）
     */
    List<HolidayVO> listEnabled(Integer year);
    
    /**
     * 获取所有可选年份
     */
    List<Integer> getYears();
}

package com.kc.benefit.service.impl;

import cn.hutool.core.util.StrUtil;
import com.kc.benefit.common.enums.CommonStatus;
import com.kc.benefit.common.exception.BusinessException;
import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.ResultCode;
import com.kc.benefit.dto.*;
import com.kc.benefit.entity.Holiday;
import com.kc.benefit.mapper.HolidayMapper;
import com.kc.benefit.service.HolidayService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 节假日服务实现
 */
@Slf4j
@Service
public class HolidayServiceImpl implements HolidayService {
    
    @Autowired
    private HolidayMapper holidayMapper;
    
    @Override
    public PageResult<HolidayVO> queryPage(HolidayQueryRequest request) {
        // 使用Mapper进行条件查询
        List<Holiday> list = holidayMapper.selectByCondition(
                request.getYear(), request.getName(), request.getStatus());
        
        // 手动分页
        int total = list.size();
        int start = (request.getPageNum() - 1) * request.getPageSize();
        int end = Math.min(start + request.getPageSize(), total);
        
        List<HolidayVO> voList = list.subList(start, end).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of((long) request.getPageNum(), (long) request.getPageSize(), (long) total, voList);
    }
    
    @Override
    public HolidayVO getDetailById(Long id) {
        Holiday holiday = holidayMapper.selectById(id);
        if (holiday == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "节假日不存在");
        }
        return convertToVO(holiday);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(HolidayRequest request) {
        Holiday holiday = new Holiday();
        BeanUtils.copyProperties(request, holiday);
        holiday.setStatus(request.getStatus() != null ? request.getStatus() : CommonStatus.ENABLED.getCode());
        holidayMapper.insert(holiday);
        return holiday.getId();
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(HolidayRequest request) {
        Holiday holiday = holidayMapper.selectById(request.getId());
        if (holiday == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "节假日不存在");
        }
        BeanUtils.copyProperties(request, holiday);
        holidayMapper.update(holiday);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(Long id, Integer status) {
        holidayMapper.updateStatus(id, status);
    }
    
    @Override
    public List<HolidayVO> listEnabled(Integer year) {
        List<Holiday> list = holidayMapper.selectByYearAndStatus(year, CommonStatus.ENABLED.getCode());
        return list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Integer> getYears() {
        // 使用Mapper查询去重排序后的年份列表
        return holidayMapper.selectDistinctYears();
    }
    
    private HolidayVO convertToVO(Holiday holiday) {
        HolidayVO vo = new HolidayVO();
        BeanUtils.copyProperties(holiday, vo);
        return vo;
    }
}

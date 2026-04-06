package com.kc.benefit.controller;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.Result;
import com.kc.benefit.dto.*;
import com.kc.benefit.service.HolidayService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 节假日管理控制器
 */
@Api(tags = "节假日管理")
@RestController
@RequestMapping("/admin/holidays")
public class HolidayController {
    
    @Autowired
    private HolidayService holidayService;
    
    @ApiOperation("分页查询节假日列表")
    @GetMapping
    public Result<PageResult<HolidayVO>> queryPage(HolidayQueryRequest request) {
        return Result.success(holidayService.queryPage(request));
    }
    
    @ApiOperation("查询所有启用的节假日（按年份）")
    @GetMapping("/enabled")
    public Result<List<HolidayVO>> listEnabled(@RequestParam(required = false) Integer year) {
        return Result.success(holidayService.listEnabled(year));
    }
    
    @ApiOperation("查询节假日详情")
    @GetMapping("/{id}")
    public Result<HolidayVO> getDetail(@PathVariable Long id) {
        return Result.success(holidayService.getDetailById(id));
    }
    
    @ApiOperation("新增节假日")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody HolidayRequest request) {
        return Result.success(holidayService.create(request));
    }
    
    @ApiOperation("编辑节假日")
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @Valid @RequestBody HolidayRequest request) {
        request.setId(id);
        holidayService.update(request);
        return Result.success();
    }
    
    @ApiOperation("启用/禁用节假日")
    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestBody StatusUpdateRequest request) {
        holidayService.updateStatus(id, request.getStatus());
        return Result.success();
    }
    
    @ApiOperation("获取所有可选年份")
    @GetMapping("/years")
    public Result<List<Integer>> getYears() {
        return Result.success(holidayService.getYears());
    }
}

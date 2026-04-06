package com.kc.benefit.controller;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.Result;
import com.kc.benefit.dto.*;
import com.kc.benefit.service.StoreService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 门店管理控制器
 */
@Api(tags = "门店管理")
@RestController
@RequestMapping("/admin/stores")
public class StoreController {
    
    @Autowired
    private StoreService storeService;
    
    @ApiOperation("分页查询门店列表")
    @GetMapping
    public Result<PageResult<StoreVO>> queryPage(StoreQueryRequest request) {
        return Result.success(storeService.queryPage(request));
    }
    
    @ApiOperation("查询商家下的所有启用门店")
    @GetMapping("/by-merchant/{merchantId}")
    public Result<List<StoreVO>> listByMerchantId(@PathVariable Long merchantId) {
        return Result.success(storeService.listByMerchantId(merchantId));
    }
    
    @ApiOperation("查询门店详情")
    @GetMapping("/{id}")
    public Result<StoreVO> getDetail(@PathVariable Long id) {
        return Result.success(storeService.getDetailById(id));
    }
    
    @ApiOperation("新增门店")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody StoreRequest request) {
        return Result.success(storeService.create(request));
    }
    
    @ApiOperation("编辑门店")
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @Valid @RequestBody StoreRequest request) {
        request.setId(id);
        storeService.update(request);
        return Result.success();
    }
    
    @ApiOperation("启用/禁用门店")
    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestBody StatusUpdateRequest request) {
        storeService.updateStatus(id, request.getStatus());
        return Result.success();
    }
}

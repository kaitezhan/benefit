package com.kc.benefit.controller;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.Result;
import com.kc.benefit.dto.*;
import com.kc.benefit.service.MerchantService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 商家管理控制器
 */
@Api(tags = "商家管理")
@RestController
@RequestMapping("/admin/merchants")
public class MerchantController {
    
    @Autowired
    private MerchantService merchantService;
    
    @ApiOperation("分页查询商家列表")
    @GetMapping
    public Result<PageResult<MerchantVO>> queryPage(MerchantQueryRequest request) {
        return Result.success(merchantService.queryPage(request));
    }
    
    @ApiOperation("查询所有启用的商家")
    @GetMapping("/enabled")
    public Result<List<MerchantVO>> listEnabled() {
        return Result.success(merchantService.listEnabled());
    }
    
    @ApiOperation("查询商家详情")
    @GetMapping("/{id}")
    public Result<MerchantVO> getDetail(@PathVariable Long id) {
        return Result.success(merchantService.getDetailById(id));
    }
    
    @ApiOperation("新增商家")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody MerchantRequest request) {
        return Result.success(merchantService.create(request));
    }
    
    @ApiOperation("编辑商家")
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @Valid @RequestBody MerchantRequest request) {
        request.setId(id);
        merchantService.update(request);
        return Result.success();
    }
    
    @ApiOperation("启用/禁用商家")
    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestBody StatusUpdateRequest request) {
        merchantService.updateStatus(id, request.getStatus());
        return Result.success();
    }
}

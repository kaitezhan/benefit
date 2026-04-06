package com.kc.benefit.controller;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.Result;
import com.kc.benefit.dto.*;
import com.kc.benefit.service.ProductService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 商品管理控制器
 */
@Api(tags = "商品管理")
@RestController
@RequestMapping("/admin/products")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    @ApiOperation("分页查询商品列表")
    @GetMapping
    public Result<PageResult<ProductVO>> queryPage(ProductQueryRequest request) {
        return Result.success(productService.queryPage(request));
    }
    
    @ApiOperation("查询商品详情")
    @GetMapping("/{id}")
    public Result<ProductDetailVO> getDetail(@PathVariable Long id) {
        return Result.success(productService.getDetail(id));
    }
    
    @ApiOperation("新增商品")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody ProductRequest request) {
        return Result.success(productService.create(request));
    }
    
    @ApiOperation("编辑商品")
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
        request.setId(id);
        productService.update(request);
        return Result.success();
    }
    
    @ApiOperation("复制商品")
    @PostMapping("/{id}/copy")
    public Result<Long> copy(@PathVariable Long id) {
        return Result.success(productService.copy(id));
    }
    
    @ApiOperation("下架商品")
    @PostMapping("/{id}/offline")
    public Result<Void> offline(@PathVariable Long id) {
        productService.offline(id);
        return Result.success();
    }
}

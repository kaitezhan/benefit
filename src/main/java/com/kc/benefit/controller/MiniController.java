package com.kc.benefit.controller;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.Result;
import com.kc.benefit.dto.*;
import com.kc.benefit.service.ProductService;
import com.kc.benefit.service.ReceiveService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 小程序端控制器
 */
@Api(tags = "小程序端接口")
@RestController
@RequestMapping("/mini")
public class MiniController {
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private ReceiveService receiveService;
    
    @ApiOperation("查询权益商品列表")
    @GetMapping("/products")
    public Result<PageResult<ProductVO>> queryProducts(MiniProductQueryRequest request,
                                                        @RequestHeader(value = "X-Member-Phone", required = false) String memberPhone) {
        return Result.success(productService.queryOnShelfProducts(request));
    }
    
    @ApiOperation("查询商品详情")
    @GetMapping("/products/{id}")
    public Result<ProductDetailVO> getProductDetail(@PathVariable Long id) {
        return Result.success(productService.getDetail(id));
    }
    
    @ApiOperation("领取权益")
    @PostMapping("/products/{id}/receive")
    public Result<ReceiveResponseVO> receive(
            @PathVariable Long id,
            @Valid @RequestBody ReceiveRequest request,
            @RequestHeader("X-Member-Phone") String memberPhone) {
        return Result.success(receiveService.receive(id, memberPhone, request));
    }
    
    @ApiOperation("查询我的权益列表")
    @GetMapping("/my/records")
    public Result<PageResult<ReceiveRecordVO>> queryMyRecords(
            MyRecordQueryRequest request,
            @RequestHeader("X-Member-Phone") String memberPhone) {
        return Result.success(receiveService.queryMyRecords(memberPhone, request));
    }
    
    @ApiOperation("查询券码详情")
    @GetMapping("/my/records/{id}")
    public Result<ReceiveRecordVO> getRecordDetail(
            @PathVariable Long id,
            @RequestHeader("X-Member-Phone") String memberPhone) {
        return Result.success(receiveService.getRecordDetail(id, memberPhone));
    }
}

package com.kc.benefit.controller;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.Result;
import com.kc.benefit.dto.*;
import com.kc.benefit.service.VerifyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 核销控制器
 */
@Api(tags = "核销接口")
@RestController
@RequestMapping("/mini/verifier")
public class VerifierController {
    
    @Autowired
    private VerifyService verifyService;
    
    @ApiOperation("检查是否为核销员")
    @GetMapping("/check")
    public Result<VerifierVO> checkVerifier(@RequestHeader("X-Member-Phone") String memberPhone) {
        VerifierVO verifier = verifyService.checkVerifier(memberPhone);
        return Result.success(verifier);
    }
    
    @ApiOperation("核销券码")
    @PostMapping("/verify")
    public Result<VerifyResponseVO> verify(
            @Valid @RequestBody VerifyRequest request,
            @RequestHeader("X-Member-Phone") String memberPhone) {
        return Result.success(verifyService.verify(memberPhone, request));
    }
    
    @ApiOperation("查询核销记录")
    @GetMapping("/records")
    public Result<PageResult<ReceiveRecordVO>> queryRecords(
            VerifierRecordQueryRequest request,
            @RequestHeader("X-Member-Phone") String memberPhone) {
        
        VerifierVO verifier = verifyService.checkVerifier(memberPhone);
        if (verifier == null) {
            return Result.failed("您不是核销员");
        }
        
        return Result.success(verifyService.queryVerifierRecords(verifier.getId(), request));
    }
}

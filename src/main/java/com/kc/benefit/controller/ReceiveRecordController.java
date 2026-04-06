package com.kc.benefit.controller;

import com.kc.benefit.common.result.PageResult;
import com.kc.benefit.common.result.Result;
import com.kc.benefit.dto.*;
import com.kc.benefit.service.ReceiveService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 领取记录管理控制器
 */
@Api(tags = "领取记录管理")
@RestController
@RequestMapping("/admin/records")
public class ReceiveRecordController {
    
    @Autowired
    private ReceiveService receiveService;
    
    @ApiOperation("分页查询领取记录")
    @GetMapping
    public Result<PageResult<ReceiveRecordVO>> queryPage(ReceiveRecordQueryRequest request) {
        return Result.success(receiveService.queryMyRecords(null, null));
    }
    
    @ApiOperation("查询领取记录详情")
    @GetMapping("/{id}")
    public Result<ReceiveRecordVO> getDetail(@PathVariable Long id) {
        return Result.success(receiveService.getRecordDetail(id, null));
    }
}

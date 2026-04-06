package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("我的权益查询请求")
public class MyRecordQueryRequest {

    @ApiModelProperty("状态: 0-未核销 1-已核销 2-已过期")
    private Integer status;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页数量", example = "30")
    private Integer pageSize = 30;
}

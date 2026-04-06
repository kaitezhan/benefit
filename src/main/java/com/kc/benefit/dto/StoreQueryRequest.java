package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("门店查询请求")
public class StoreQueryRequest {

    @ApiModelProperty("商家ID")
    private Long merchantId;

    @ApiModelProperty("门店名称")
    private String name;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页数量", example = "30")
    private Integer pageSize = 30;
}

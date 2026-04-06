package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("小程序商品查询请求")
public class MiniProductQueryRequest {

    @ApiModelProperty("所属区域")
    private String region;

    @ApiModelProperty("所属类目")
    private String category;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页数量", example = "30")
    private Integer pageSize = 30;
}

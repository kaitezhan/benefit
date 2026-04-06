package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("节假日查询请求")
public class HolidayQueryRequest {

    @ApiModelProperty("年份")
    private Integer year;

    @ApiModelProperty("节假日名称")
    private String name;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页数量", example = "30")
    private Integer pageSize = 30;
}

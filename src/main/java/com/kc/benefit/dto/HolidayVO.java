package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
@ApiModel("节假日VO")
public class HolidayVO {

    @ApiModelProperty("主键ID")
    private Long id;

    @ApiModelProperty("年份")
    private Integer year;

    @ApiModelProperty("节假日名称")
    private String name;

    @ApiModelProperty("开始日期")
    private LocalDate startDate;

    @ApiModelProperty("结束日期")
    private LocalDate endDate;

    @ApiModelProperty("状态: 0-禁用 1-启用")
    private Integer status;

    @ApiModelProperty("备注")
    private String remark;
}

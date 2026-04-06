package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;

/**
 * 节假日新增/编辑请求
 */
@Data
@ApiModel("节假日请求")
public class HolidayRequest {
    
    @ApiModelProperty(hidden = true)
    private Long id;
    
    @NotNull(message = "年份不能为空")
    @ApiModelProperty("年份")
    private Integer year;
    
    @NotBlank(message = "节假日名称不能为空")
    @Size(max = 20, message = "节假日名称不能超过20个字")
    @ApiModelProperty("节假日名称")
    private String name;
    
    @NotNull(message = "开始日期不能为空")
    @ApiModelProperty("开始日期")
    private LocalDate startDate;
    
    @NotNull(message = "结束日期不能为空")
    @ApiModelProperty("结束日期")
    private LocalDate endDate;
    
    @Size(max = 200, message = "备注不能超过200个字")
    @ApiModelProperty("备注")
    private String remark;
    
    @ApiModelProperty("状态: 0-禁用 1-启用")
    private Integer status;
}

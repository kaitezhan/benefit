package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * 门店新增/编辑请求
 */
@Data
@ApiModel("门店请求")
public class StoreRequest {
    
    @ApiModelProperty(hidden = true)
    private Long id;
    
    @NotNull(message = "商家ID不能为空")
    @ApiModelProperty("商家ID")
    private Long merchantId;
    
    @NotBlank(message = "门店名称不能为空")
    @Size(max = 50, message = "门店名称不能超过50个字")
    @ApiModelProperty("门店名称")
    private String name;
    
    @NotBlank(message = "门店地址不能为空")
    @Size(max = 200, message = "门店地址不能超过200个字")
    @ApiModelProperty("门店地址")
    private String address;
    
    @NotBlank(message = "门店图片不能为空")
    @ApiModelProperty("门店图片URL")
    private String imageUrl;
    
    @ApiModelProperty("状态: 0-禁用 1-启用")
    private Integer status;
}

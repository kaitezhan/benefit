package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 商家新增/编辑请求
 */
@Data
@ApiModel("商家请求")
public class MerchantRequest {
    
    @ApiModelProperty(hidden = true)
    private Long id;
    
    @NotBlank(message = "商家名称(简体)不能为空")
    @Size(max = 20, message = "商家名称不能超过20个字")
    @ApiModelProperty("商家名称(简体)")
    private String nameZh;
    
    @NotBlank(message = "商家名称(繁体)不能为空")
    @Size(max = 20, message = "商家名称不能超过20个字")
    @ApiModelProperty("商家名称(繁体)")
    private String nameHk;
    
    @Size(max = 200, message = "商家介绍不能超过200个字")
    @ApiModelProperty("商家介绍(简体)")
    private String introZh;
    
    @Size(max = 200, message = "商家介绍不能超过200个字")
    @ApiModelProperty("商家介绍(繁体)")
    private String introHk;
    
    @NotBlank(message = "所属类目不能为空")
    @ApiModelProperty("所属类目: RESTAURANT/COFFEE/BEAUTY/DAILY")
    private String category;
    
    @NotBlank(message = "所属区域不能为空")
    @ApiModelProperty("所属区域: HK/MAINLAND")
    private String region;
    
    @NotBlank(message = "联系人不能为空")
    @Size(max = 20, message = "联系人不能超过20个字")
    @ApiModelProperty("联系人")
    private String contactName;
    
    @NotBlank(message = "联系电话不能为空")
    @Size(max = 20, message = "联系电话不能超过20个字")
    @ApiModelProperty("联系电话")
    private String contactPhone;
    
    @ApiModelProperty("状态: 0-禁用 1-启用")
    private Integer status;
}

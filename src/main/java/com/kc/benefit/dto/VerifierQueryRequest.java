package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 核销员查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("核销员查询请求")
public class VerifierQueryRequest extends PageRequest {
    
    @ApiModelProperty("姓名")
    private String name;
    
    @ApiModelProperty("手机区号")
    private String phoneCode;
    
    @ApiModelProperty("手机号")
    private String phone;
    
    @ApiModelProperty("所属商家ID")
    private Long merchantId;
    
    @ApiModelProperty("所属门店ID")
    private Long storeId;
    
    @ApiModelProperty("状态")
    private Integer status;
}

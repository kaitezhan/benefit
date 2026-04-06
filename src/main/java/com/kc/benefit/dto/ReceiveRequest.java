package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 领取权益请求
 */
@Data
@ApiModel("领取权益请求")
public class ReceiveRequest {
    
    @NotBlank(message = "领取类型不能为空")
    @ApiModelProperty("领取类型: AUTO-系统自动生成 FIXED-固定核销码")
    private String receiveType;
    
    @ApiModelProperty("固定核销码(receiveType=FIXED时必填)")
    private String fixedCode;
    
    @ApiModelProperty("门店ID(receiveType=FIXED时必填)")
    private Long storeId;
}

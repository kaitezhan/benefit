package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 核销请求
 */
@Data
@ApiModel("核销请求")
public class VerifyRequest {
    
    @NotBlank(message = "券码不能为空")
    @ApiModelProperty("券码编号或固定核销码")
    private String codeNo;
    
    @NotBlank(message = "核销方式不能为空")
    @ApiModelProperty("核销方式: SCAN-扫码 INPUT-输入")
    private String verifyType;
    
    @NotNull(message = "门店ID不能为空")
    @ApiModelProperty("核销门店ID")
    private Long storeId;
}

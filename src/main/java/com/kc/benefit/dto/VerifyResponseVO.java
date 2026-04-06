package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 核销响应VO
 */
@Data
@ApiModel("核销响应信息")
public class VerifyResponseVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty("领取记录ID")
    private Long recordId;
    
    @ApiModelProperty("券码编号")
    private String codeNo;
    
    @ApiModelProperty("商品名称")
    private String productName;
    
    @ApiModelProperty("商家名称")
    private String merchantName;
    
    @ApiModelProperty("面值")
    private BigDecimal faceValue;
    
    @ApiModelProperty("会员手机号(脱敏)")
    private String memberPhone;
    
    @ApiModelProperty("核销时间")
    private LocalDateTime verifyTime;
}

package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 领取响应VO
 */
@Data
@ApiModel("领取响应信息")
public class ReceiveResponseVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty("领取记录ID")
    private Long recordId;
    
    @ApiModelProperty("券码编号")
    private String codeNo;
    
    @ApiModelProperty("券码类型")
    private String codeType;
    
    @ApiModelProperty("二维码URL")
    private String qrCodeUrl;
    
    @ApiModelProperty("有效期截止时间")
    private LocalDateTime validityEndTime;
    
    @ApiModelProperty("状态")
    private Integer status;
    
    @ApiModelProperty("核销成功标识(固定核销码类型)")
    private Boolean verifySuccess;
}

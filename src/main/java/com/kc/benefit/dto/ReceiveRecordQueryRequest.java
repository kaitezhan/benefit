package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 领取记录查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("领取记录查询请求")
public class ReceiveRecordQueryRequest extends PageRequest {
    
    @ApiModelProperty("券码编号")
    private String codeNo;
    
    @ApiModelProperty("券码类型")
    private String codeType;
    
    @ApiModelProperty("商品ID/编号")
    private String productIdOrNo;
    
    @ApiModelProperty("商品名称")
    private String productName;
    
    @ApiModelProperty("商家ID")
    private Long merchantId;
    
    @ApiModelProperty("类目")
    private String category;
    
    @ApiModelProperty("区域")
    private String region;
    
    @ApiModelProperty("会员手机号")
    private String memberPhone;
    
    @ApiModelProperty("领取时间-起")
    private LocalDateTime receiveTimeBegin;
    
    @ApiModelProperty("领取时间-止")
    private LocalDateTime receiveTimeEnd;
    
    @ApiModelProperty("核销时间-起")
    private LocalDateTime verifyTimeBegin;
    
    @ApiModelProperty("核销时间-止")
    private LocalDateTime verifyTimeEnd;
    
    @ApiModelProperty("状态")
    private Integer status;
}

package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 领取记录VO
 */
@Data
@ApiModel("领取记录信息")
public class ReceiveRecordVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty("主键ID")
    private Long id;
    
    @ApiModelProperty("券码编号")
    private String codeNo;
    
    @ApiModelProperty("券码类型")
    private String codeType;
    
    @ApiModelProperty("商品ID")
    private Long productId;
    
    @ApiModelProperty("商品编号")
    private String productNo;
    
    @ApiModelProperty("商品名称(简体)")
    private String productNameZh;
    
    @ApiModelProperty("商品名称(繁体)")
    private String productNameHk;
    
    @ApiModelProperty("商家ID")
    private Long merchantId;
    
    @ApiModelProperty("商家名称(简体)")
    private String merchantNameZh;
    
    @ApiModelProperty("商家名称(繁体)")
    private String merchantNameHk;
    
    @ApiModelProperty("所属类目")
    private String category;
    
    @ApiModelProperty("所属区域")
    private String region;
    
    @ApiModelProperty("会员手机号")
    private String memberPhone;
    
    @ApiModelProperty("面值(RMB)")
    private BigDecimal faceValueRmb;
    
    @ApiModelProperty("面值(HKD)")
    private BigDecimal faceValueHkd;
    
    @ApiModelProperty("有效期截止时间")
    private LocalDateTime validityEndTime;
    
    @ApiModelProperty("领取时间")
    private LocalDateTime receiveTime;
    
    @ApiModelProperty("状态: 0-未核销 1-已核销 2-已过期")
    private Integer status;
    
    @ApiModelProperty("核销时间")
    private LocalDateTime verifyTime;
    
    @ApiModelProperty("核销人姓名")
    private String verifierName;
    
    @ApiModelProperty("核销门店名称")
    private String storeName;
}

package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 商品查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("商品查询请求")
public class ProductQueryRequest extends PageRequest {
    
    @ApiModelProperty("商品ID/编号")
    private String productIdOrNo;
    
    @ApiModelProperty("商品名称")
    private String productName;
    
    @ApiModelProperty("商家ID/名称")
    private String merchantIdOrName;
    
    @ApiModelProperty("券码生成方式")
    private String codeType;
    
    @ApiModelProperty("上架开始时间-起")
    private LocalDateTime shelfStartTimeBegin;
    
    @ApiModelProperty("上架开始时间-止")
    private LocalDateTime shelfStartTimeEnd;
    
    @ApiModelProperty("状态")
    private Integer status;
}

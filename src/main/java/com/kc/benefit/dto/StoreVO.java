package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 门店VO
 */
@Data
@ApiModel("门店信息")
public class StoreVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty("主键ID")
    private Long id;
    
    @ApiModelProperty("门店编号")
    private String storeNo;
    
    @ApiModelProperty("商家ID")
    private Long merchantId;
    
    @ApiModelProperty("门店名称")
    private String name;
    
    @ApiModelProperty("门店地址")
    private String address;
    
    @ApiModelProperty("门店图片URL")
    private String imageUrl;
    
    @ApiModelProperty("固定核销码")
    private String fixedCode;
    
    @ApiModelProperty("状态: 0-禁用 1-启用")
    private Integer status;
}

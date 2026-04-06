package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商家VO
 */
@Data
@ApiModel("商家信息")
public class MerchantVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty("主键ID")
    private Long id;
    
    @ApiModelProperty("商家编号")
    private String merchantNo;
    
    @ApiModelProperty("商家名称(简体)")
    private String nameZh;
    
    @ApiModelProperty("商家名称(繁体)")
    private String nameHk;
    
    @ApiModelProperty("商家介绍(简体)")
    private String introZh;
    
    @ApiModelProperty("商家介绍(繁体)")
    private String introHk;
    
    @ApiModelProperty("所属类目")
    private String category;
    
    @ApiModelProperty("所属区域")
    private String region;
    
    @ApiModelProperty("联系人")
    private String contactName;
    
    @ApiModelProperty("联系电话")
    private String contactPhone;
    
    @ApiModelProperty("状态: 0-禁用 1-启用")
    private Integer status;
    
    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;
    
    @ApiModelProperty("更新时间")
    private LocalDateTime updateTime;
}

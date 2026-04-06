package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 商家查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("商家查询请求")
public class MerchantQueryRequest extends PageRequest {
    
    @ApiModelProperty("商家名称")
    private String name;
    
    @ApiModelProperty("所属类目")
    private String category;
    
    @ApiModelProperty("所属区域")
    private String region;
    
    @ApiModelProperty("状态: 0-禁用 1-启用")
    private Integer status;
}

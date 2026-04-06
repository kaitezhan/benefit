package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 核销员VO
 */
@Data
@ApiModel("核销员信息")
public class VerifierVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty("核销员ID")
    private Long id;
    
    @ApiModelProperty("核销员编号")
    private String verifierNo;
    
    @ApiModelProperty("姓名")
    private String name;
    
    @ApiModelProperty("手机区号")
    private String phoneCode;
    
    @ApiModelProperty("手机号")
    private String phone;
    
    @ApiModelProperty("状态")
    private Integer status;
    
    @ApiModelProperty("关联门店列表")
    private List<StoreVO> stores;
}

package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * 核销员新增/编辑请求
 */
@Data
@ApiModel("核销员请求")
public class VerifierRequest {
    
    @ApiModelProperty(hidden = true)
    private Long id;
    
    @NotBlank(message = "姓名不能为空")
    @Size(max = 20, message = "姓名不能超过20个字")
    @ApiModelProperty("姓名")
    private String name;
    
    @NotBlank(message = "手机区号不能为空")
    @ApiModelProperty("手机区号: 86/852")
    private String phoneCode;
    
    @NotBlank(message = "手机号不能为空")
    @Size(max = 20, message = "手机号不能超过20个字")
    @ApiModelProperty("手机号")
    private String phone;
    
    @NotNull(message = "关联门店不能为空")
    @ApiModelProperty("关联门店ID列表")
    private List<Long> storeIds;
    
    @Size(max = 200, message = "备注不能超过200个字")
    @ApiModelProperty("备注")
    private String remark;
    
    @ApiModelProperty("状态: 0-禁用 1-启用")
    private Integer status;
}

package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 核销员实体类
 */
@Data
public class Verifier implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 核销员编号
     */
    private String verifierNo;
    
    /**
     * 姓名
     */
    private String name;
    
    /**
     * 手机区号: 86/852
     */
    private String phoneCode;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 状态: 0-禁用 1-启用
     */
    private Integer status;
    
    /**
     * 备注
     */
    private String remark;
    
    /**
     * 删除标记: 0-未删除 1-已删除
     */
    private Integer deleted;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 创建人
     */
    private String createBy;
    
    /**
     * 更新人
     */
    private String updateBy;
}

package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商家实体类
 */
@Data
public class Merchant implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 商家编号
     */
    private String merchantNo;
    
    /**
     * 商家名称(简体)
     */
    private String nameZh;
    
    /**
     * 商家名称(繁体)
     */
    private String nameHk;
    
    /**
     * 商家介绍(简体)
     */
    private String introZh;
    
    /**
     * 商家介绍(繁体)
     */
    private String introHk;
    
    /**
     * 所属类目: RESTAURANT/COFFEE/BEAUTY/DAILY
     */
    private String category;
    
    /**
     * 所属区域: HK/MAINLAND
     */
    private String region;
    
    /**
     * 联系人
     */
    private String contactName;
    
    /**
     * 联系电话
     */
    private String contactPhone;
    
    /**
     * 状态: 0-禁用 1-启用
     */
    private Integer status;
    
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

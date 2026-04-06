package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 门店实体类
 */
@Data
public class MerchantStore implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 门店编号
     */
    private String storeNo;
    
    /**
     * 商家ID
     */
    private Long merchantId;
    
    /**
     * 门店名称
     */
    private String name;
    
    /**
     * 门店地址
     */
    private String address;
    
    /**
     * 门店图片URL
     */
    private String imageUrl;
    
    /**
     * 固定核销码(6位数字)
     */
    private String fixedCode;
    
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
}

package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 领取记录快照实体类
 */
@Data
public class ReceiveRecordSnapshot implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 领取记录ID
     */
    private Long recordId;
    
    /**
     * 商品编号
     */
    private String productNo;
    
    /**
     * 商品名称(简体)
     */
    private String productNameZh;
    
    /**
     * 商品名称(繁体)
     */
    private String productNameHk;
    
    /**
     * 商家编号
     */
    private String merchantNo;
    
    /**
     * 商家名称(简体)
     */
    private String merchantNameZh;
    
    /**
     * 商家名称(繁体)
     */
    private String merchantNameHk;
    
    /**
     * 所属类目
     */
    private String category;
    
    /**
     * 所属区域
     */
    private String region;
    
    /**
     * 面值(RMB)
     */
    private BigDecimal faceValueRmb;
    
    /**
     * 面值(HKD)
     */
    private BigDecimal faceValueHkd;
    
    /**
     * 核销人姓名
     */
    private String verifierName;
    
    /**
     * 核销门店名称
     */
    private String storeName;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}

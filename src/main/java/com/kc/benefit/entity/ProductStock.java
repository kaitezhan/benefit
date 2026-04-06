package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商品库存实体类
 */
@Data
public class ProductStock implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 商品ID
     */
    private Long productId;
    
    /**
     * 库存总数量
     */
    private Integer totalStock;
    
    /**
     * 剩余库存数量
     */
    private Integer remainStock;
    
    /**
     * 已领取数量
     */
    private Integer receivedCount;
    
    /**
     * 已核销数量
     */
    private Integer verifiedCount;
    
    /**
     * 每人限领数量 0-不限制
     */
    private Integer limitPerUser;
    
    /**
     * 每人每天限领数量 0-不限制
     */
    private Integer limitPerDay;
    
    /**
     * 每人每月限领数量 0-不限制
     */
    private Integer limitPerMonth;
    
    /**
     * 乐观锁版本号
     */
    private Integer version;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}

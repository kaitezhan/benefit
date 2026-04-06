package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 领取记录实体类
 */
@Data
public class ReceiveRecord implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 记录编号
     */
    private String recordNo;
    
    /**
     * 券码编号
     */
    private String codeNo;
    
    /**
     * 券码类型: FIXED/AUTO
     */
    private String codeType;
    
    /**
     * 商品ID
     */
    private Long productId;
    
    /**
     * 商家ID
     */
    private Long merchantId;
    
    /**
     * 会员手机号
     */
    private String memberPhone;
    
    /**
     * 领取时间
     */
    private LocalDateTime receiveTime;
    
    /**
     * 有效期截止时间
     */
    private LocalDateTime validityEndTime;
    
    /**
     * 状态: 0-未核销 1-已核销 2-已过期
     */
    private Integer status;
    
    /**
     * 核销时间
     */
    private LocalDateTime verifyTime;
    
    /**
     * 核销员ID
     */
    private Long verifierId;
    
    /**
     * 核销门店ID
     */
    private Long storeId;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}

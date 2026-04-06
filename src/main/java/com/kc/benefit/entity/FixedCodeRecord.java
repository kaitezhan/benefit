package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 固定核销码记录实体类
 */
@Data
public class FixedCodeRecord implements Serializable {
    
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
     * 门店ID
     */
    private Long storeId;
    
    /**
     * 固定核销码
     */
    private String fixedCode;
    
    /**
     * 商品ID
     */
    private Long productId;
    
    /**
     * 会员手机号
     */
    private String memberPhone;
    
    /**
     * 领取时间
     */
    private LocalDateTime receiveTime;
    
    /**
     * 状态: 0-未核销 1-已核销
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
     * 创建时间
     */
    private LocalDateTime createTime;
}

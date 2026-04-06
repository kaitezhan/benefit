package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 核销员门店关联实体类
 */
@Data
public class VerifierStoreRel implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 核销员ID
     */
    private Long verifierId;
    
    /**
     * 商家ID
     */
    private Long merchantId;
    
    /**
     * 门店ID
     */
    private Long storeId;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}

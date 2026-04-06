package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 操作日志实体类
 */
@Data
public class OperationLog implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 操作模块: MERCHANT/VERIFIER/HOLIDAY/PRODUCT等
     */
    private String module;
    
    /**
     * 操作动作: CREATE/UPDATE/DELETE/STATUS_CHANGE等
     */
    private String action;
    
    /**
     * 操作对象类型
     */
    private String targetType;
    
    /**
     * 操作对象ID
     */
    private Long targetId;
    
    /**
     * 操作对象描述
     */
    private String targetDesc;
    
    /**
     * 操作前数据(JSON快照)
     */
    private String beforeData;
    
    /**
     * 操作后数据(JSON快照)
     */
    private String afterData;
    
    /**
     * 操作人
     */
    private String operator;
    
    /**
     * 操作时间
     */
    private LocalDateTime operatorTime;
    
    /**
     * 操作IP
     */
    private String ip;
}

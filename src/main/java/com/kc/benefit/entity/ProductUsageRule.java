package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 商品使用规则实体类
 */
@Data
public class ProductUsageRule implements Serializable {
    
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
     * 有效期类型: DAYS(按天数)/PERIOD(按日期段)
     */
    private String validityType;
    
    /**
     * 有效期天数
     */
    private Integer validityDays;
    
    /**
     * 有效期开始日期
     */
    private LocalDate validityStartDate;
    
    /**
     * 有效期结束日期
     */
    private LocalDate validityEndDate;
    
    /**
     * 不可用日期类型: WEEKEND/HOLIDAY，多选用逗号分隔
     */
    private String unavailableType;
    
    /**
     * 不可用节假日ID列表，逗号分隔
     */
    private String unavailableHolidayIds;
    
    /**
     * 适用范围
     */
    private String usageScope;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}

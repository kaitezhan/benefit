package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商品实体类
 */
@Data
public class Product implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 商品编号
     */
    private String productNo;
    
    /**
     * 商品名称(简体)
     */
    private String nameZh;
    
    /**
     * 商品名称(繁体)
     */
    private String nameHk;
    
    /**
     * 副标题(简体)
     */
    private String subtitleZh;
    
    /**
     * 副标题(繁体)
     */
    private String subtitleHk;
    
    /**
     * 使用说明(简体)
     */
    private String usageDescZh;
    
    /**
     * 使用说明(繁体)
     */
    private String usageDescHk;
    
    /**
     * 商家ID
     */
    private Long merchantId;
    
    /**
     * 所属类目
     */
    private String category;
    
    /**
     * 所属区域
     */
    private String region;
    
    /**
     * 券码生成方式: FIXED/AUTO
     */
    private String codeType;
    
    /**
     * 上架开始时间
     */
    private LocalDateTime shelfStartTime;
    
    /**
     * 上架结束时间
     */
    private LocalDateTime shelfEndTime;
    
    /**
     * 排序权重 0-9999
     */
    private Integer sortWeight;
    
    /**
     * 是否置顶: 0-否 1-是
     */
    private Integer isTop;
    
    /**
     * 状态: 0-草稿 1-待上架 2-已上架 3-已下架 4-已售罄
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

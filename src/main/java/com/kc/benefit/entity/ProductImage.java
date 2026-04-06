package com.kc.benefit.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商品图片实体类
 */
@Data
public class ProductImage implements Serializable {
    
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
     * 语言: zh-Hans(简体)/zh-Hant(繁体)
     */
    private String lang;
    
    /**
     * 图片类型: THUMBNAIL(缩略图)/CAROUSEL(轮播图)
     */
    private String imageType;
    
    /**
     * 图片URL
     */
    private String imageUrl;
    
    /**
     * 排序序号
     */
    private Integer sortOrder;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}

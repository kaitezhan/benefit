package com.kc.benefit.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 商品状态枚举
 */
@Getter
@AllArgsConstructor
public enum ProductStatus {
    
    DRAFT(0, "草稿"),
    PENDING(1, "待上架"),
    ON_SHELF(2, "已上架"),
    OFF_SHELF(3, "已下架"),
    SOLD_OUT(4, "已售罄");
    
    private final Integer code;
    private final String desc;
    
    public static ProductStatus getByCode(Integer code) {
        for (ProductStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}

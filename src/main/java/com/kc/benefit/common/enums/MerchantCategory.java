package com.kc.benefit.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 商家类目枚举
 */
@Getter
@AllArgsConstructor
public enum MerchantCategory {
    
    RESTAURANT("RESTAURANT", "餐厅美食"),
    COFFEE("COFFEE", "咖啡茶饮"),
    BEAUTY("BEAUTY", "美容护肤"),
    DAILY("DAILY", "生活百货");
    
    private final String code;
    private final String desc;
    
    public static MerchantCategory getByCode(String code) {
        for (MerchantCategory category : values()) {
            if (category.getCode().equals(code)) {
                return category;
            }
        }
        return null;
    }
}

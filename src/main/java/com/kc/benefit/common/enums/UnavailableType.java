package com.kc.benefit.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 不可用日期类型枚举
 */
@Getter
@AllArgsConstructor
public enum UnavailableType {
    
    WEEKEND("WEEKEND", "周末不可用"),
    HOLIDAY("HOLIDAY", "节假日不可用");
    
    private final String code;
    private final String desc;
    
    public static UnavailableType getByCode(String code) {
        for (UnavailableType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}

package com.kc.benefit.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 有效期类型枚举
 */
@Getter
@AllArgsConstructor
public enum ValidityType {
    
    DAYS("DAYS", "按天数"),
    PERIOD("PERIOD", "按日期段");
    
    private final String code;
    private final String desc;
    
    public static ValidityType getByCode(String code) {
        for (ValidityType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}

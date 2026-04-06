package com.kc.benefit.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 券码类型枚举
 */
@Getter
@AllArgsConstructor
public enum CodeType {
    
    FIXED("FIXED", "固定核销码"),
    AUTO("AUTO", "系统自动生成");
    
    private final String code;
    private final String desc;
    
    public static CodeType getByCode(String code) {
        for (CodeType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}

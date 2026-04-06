package com.kc.benefit.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 区域枚举
 */
@Getter
@AllArgsConstructor
public enum Region {
    
    HK("HK", "香港", "HKD"),
    MAINLAND("MAINLAND", "内地", "CNY");
    
    private final String code;
    private final String desc;
    private final String currency;
    
    public static Region getByCode(String code) {
        for (Region region : values()) {
            if (region.getCode().equals(code)) {
                return region;
            }
        }
        return null;
    }
}

package com.kc.benefit.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 领取记录状态枚举
 */
@Getter
@AllArgsConstructor
public enum RecordStatus {
    
    UNUSED(0, "未核销"),
    USED(1, "已核销"),
    EXPIRED(2, "已过期");
    
    private final Integer code;
    private final String desc;
    
    public static RecordStatus getByCode(Integer code) {
        for (RecordStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}

package com.kc.benefit.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 响应状态码
 */
@Getter
@AllArgsConstructor
public enum ResultCode {
    
    SUCCESS(200, "操作成功"),
    FAILED(500, "操作失败"),
    VALIDATE_FAILED(400, "参数校验失败"),
    UNAUTHORIZED(401, "未登录或token已过期"),
    FORBIDDEN(403, "没有相关权限"),
    NOT_FOUND(404, "资源不存在"),
    
    // 业务错误码 400xxx - 领取相关
    STOCK_NOT_ENOUGH(400001, "券已被领完，试试其他爆款吧"),
    LIMIT_PER_USER_EXCEEDED(400002, "每人限领已达上限"),
    LIMIT_PER_DAY_EXCEEDED(400003, "每人每天限领已达上限"),
    LIMIT_PER_MONTH_EXCEEDED(400004, "每人每月限领已达上限"),
    FIXED_CODE_ERROR(400005, "优惠码不正确，请再次输入"),
    VALIDITY_EXPIRED(400006, "有效期不符"),
    WEEKEND_UNAVAILABLE(400007, "周末不可用"),
    HOLIDAY_UNAVAILABLE(400008, "节假日不可用"),
    STORE_NOT_APPLICABLE(400009, "当前门店不适用"),
    
    // 业务错误码 4001xx - 核销相关
    CODE_NOT_FOUND(400101, "券码不存在"),
    CODE_ALREADY_USED(400102, "券码已核销"),
    CODE_ALREADY_EXPIRED(400103, "券码已过期"),
    VERIFIER_NO_PERMISSION(400104, "核销员无权限"),
    
    // 业务错误码 4002xx - 商品相关
    PRODUCT_OFF_SHELF(400201, "商品已下架不可编辑"),
    STOCK_LESS_THAN_RECEIVED(400202, "库存总数不能小于已领取数量"),
    PRODUCT_NOT_ON_SHELF(400203, "商品未上架"),
    PRODUCT_SOLD_OUT(400204, "商品已售罄"),
    
    // 业务错误码 4003xx - 商家相关
    MERCHANT_NOT_FOUND(400301, "商家不存在"),
    MERCHANT_DISABLED(400302, "商家已禁用"),
    
    // 业务错误码 4004xx - 核销员相关
    VERIFIER_NOT_FOUND(400401, "核销员不存在"),
    VERIFIER_DISABLED(400402, "核销员已禁用"),
    
    // 业务错误码 4005xx - 门店相关
    STORE_NOT_FOUND(400501, "门店不存在"),
    STORE_DISABLED(400502, "门店已禁用"),
    
    // 业务错误码 4006xx - 会员相关
    MEMBER_NOT_FOUND(400601, "会员不存在");
    
    private final Integer code;
    private final String message;
}

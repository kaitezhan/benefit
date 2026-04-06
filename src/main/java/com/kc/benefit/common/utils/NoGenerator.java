package com.kc.benefit.common.utils;

import cn.hutool.core.util.RandomUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 编号生成工具类
 */
public class NoGenerator {
    
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    
    /**
     * 生成商品编号
     * 格式: CP + 年月日时分秒 + 4位随机数
     */
    public static String generateProductNo() {
        return "CP" + LocalDateTime.now().format(DATE_TIME_FORMATTER) + RandomUtil.randomNumbers(4);
    }
    
    /**
     * 生成商家编号
     * 格式: M + 年月日时分秒 + 4位随机数
     */
    public static String generateMerchantNo() {
        return "M" + LocalDateTime.now().format(DATE_TIME_FORMATTER) + RandomUtil.randomNumbers(4);
    }
    
    /**
     * 生成门店编号
     * 格式: S + 年月日时分秒 + 4位随机数
     */
    public static String generateStoreNo() {
        return "S" + LocalDateTime.now().format(DATE_TIME_FORMATTER) + RandomUtil.randomNumbers(4);
    }
    
    /**
     * 生成核销员编号
     * 格式: V + 年月日时分秒 + 4位随机数
     */
    public static String generateVerifierNo() {
        return "V" + LocalDateTime.now().format(DATE_TIME_FORMATTER) + RandomUtil.randomNumbers(4);
    }
    
    /**
     * 生成券码编号
     * 格式: CP + 年月日时分秒 + 6位随机数
     */
    public static String generateCodeNo(String prefix) {
        return prefix + LocalDateTime.now().format(DATE_TIME_FORMATTER) + RandomUtil.randomNumbers(6);
    }
    
    /**
     * 生成记录编号
     * 格式: R + 年月日时分秒 + 6位随机数
     */
    public static String generateRecordNo() {
        return "R" + LocalDateTime.now().format(DATE_TIME_FORMATTER) + RandomUtil.randomNumbers(6);
    }
    
    /**
     * 生成固定核销码（6位数字）
     */
    public static String generateFixedCode() {
        return RandomUtil.randomNumbers(6);
    }
}

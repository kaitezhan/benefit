package com.kc.benefit;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 会员权益商品服务启动类
 */
@SpringBootApplication
@MapperScan("com.kc.benefit.mapper")
@EnableScheduling
public class BenefitServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(BenefitServiceApplication.class, args);
    }
}

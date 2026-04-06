package com.kc.benefit.config;

import com.kc.benefit.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 定时任务
 */
@Slf4j
@Component
public class ScheduleTask {
    
    @Autowired
    private ProductService productService;
    
    /**
     * 更新商品状态（每分钟执行）
     */
    @Scheduled(cron = "0 * * * * ?")
    public void updateProductStatus() {
        log.info("开始执行更新商品状态定时任务");
        try {
            productService.updateProductStatus();
            log.info("更新商品状态定时任务执行完成");
        } catch (Exception e) {
            log.error("更新商品状态定时任务执行失败", e);
        }
    }
}

package com.tlias.taskexecutionsystem.component;
import com.tlias.taskexecutionsystem.Service.SeckillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 高併發秒殺模擬測試
 */
@Component
public class HighConcurrencySeckillTest {

    @Autowired
    private SeckillService seckillService;

    @PostConstruct
    public void testSeckill() throws InterruptedException {
        Long productId = 1L;
        int stock = 10;
        int users = 50; // 模擬 50 個用戶同時秒殺

        // 初始化庫存
        seckillService.initStock(productId, stock);

        ExecutorService executor = Executors.newFixedThreadPool(20);
        CountDownLatch latch = new CountDownLatch(users);

        for (int i = 0; i < users; i++) {
            executor.submit(() -> {
                try {
                    boolean success = seckillService.seckill(productId);
                    // 可選：額外輸出用戶線程信息
                    // System.out.println(Thread.currentThread().getName() + " 秒殺結果：" + success);
                } finally {
                    latch.countDown();
                }
            });
        }

        // 等待所有請求完成
        latch.await();
        executor.shutdown();

        System.out.println("模擬秒殺結束！");
    }
}

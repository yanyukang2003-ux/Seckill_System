package com.tlias.taskexecutionsystem;

import java.util.concurrent.atomic.AtomicInteger;

public class SeckillService {

    // 模擬庫存
    private AtomicInteger stock = new AtomicInteger(10);

    /**
     * 秒殺方法
     */
    public boolean seckill() {
        while (true) {
            int currentStock = stock.get();

            if (currentStock <= 0) {
                return false; // 沒庫存了
            }

            // CAS 原子更新
            boolean success = stock.compareAndSet(
                    currentStock,
                    currentStock - 1
            );

            if (success) {
                System.out.println(
                        Thread.currentThread().getName() +
                                " 秒殺成功，剩餘庫存：" + (currentStock - 1)
                );
                return true;
            }
            // 失敗就重試
        }
    }
}

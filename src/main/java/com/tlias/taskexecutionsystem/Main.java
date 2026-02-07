package com.tlias.taskexecutionsystem;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        SeckillService service = new SeckillService();

        // 線程池
        ExecutorService pool = Executors.newFixedThreadPool(20);

        // 模擬 100 個用戶搶 10 件商品
        for (int i = 0; i < 100; i++) {
            pool.execute(new UserTask(service));
        }

        pool.shutdown();
    }
}

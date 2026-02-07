package com.tlias.taskexecutionsystem;

public class UserTask implements Runnable {

    private SeckillService seckillService;

    public UserTask(SeckillService seckillService) {
        this.seckillService = seckillService;
    }

    @Override
    public void run() {
        seckillService.seckill();
    }
}

package com.tlias.taskexecutionsystem.Service;

public interface SeckillService {

    boolean seckill(Long productId);
    void initStock(Long productId, int count);
}

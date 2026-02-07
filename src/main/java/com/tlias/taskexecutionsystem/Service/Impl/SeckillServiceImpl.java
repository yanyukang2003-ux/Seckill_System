package com.tlias.taskexecutionsystem.Service.Impl;

import com.tlias.taskexecutionsystem.Service.SeckillService;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;

import org.springframework.data.redis.core.script.DefaultRedisScript;


import java.util.Collections;

@Service
public class SeckillServiceImpl implements SeckillService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    // Lua 腳本：判斷庫存 > 0 扣庫存，否則返回 0
    private static final String SECKILL_LUA =
            "local stock = tonumber(redis.call('get', KEYS[1])) " +
                    "if stock <= 0 then return 0 end " +
                    "redis.call('decr', KEYS[1]) " +
                    "return 1";

    /**
     * 初始化庫存
     */
    @Override
    public void initStock(Long productId, int count) {
        String key = "product_stock:" + productId;
        redisTemplate.opsForValue().set(key, String.valueOf(count));
        System.out.println("初始化商品 " + productId + " 庫存為：" + count);
    }

    /**
     * 秒殺方法
     */
    @Override
    public boolean seckill(Long productId) {
        String key = "product_stock:" + productId;

        // 使用 DefaultRedisScript 執行 Lua 腳本
        DefaultRedisScript<Long> redisScript = new DefaultRedisScript<>();
        redisScript.setScriptText(SECKILL_LUA);
        redisScript.setResultType(Long.class);

        Long result = redisTemplate.execute(
                redisScript,
                Collections.singletonList(key) // KEYS
        );

        if (result != null && result == 1) {
            System.out.println(Thread.currentThread().getName() + " 秒殺商品 " + productId + " 成功！");
            return true;
        } else {
            System.out.println(Thread.currentThread().getName() + " 秒殺商品 " + productId + " 失敗，庫存不足");
            return false;
        }
    }
}




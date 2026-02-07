package com.tlias.taskexecutionsystem.component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;


@Component
public class RedisTest {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @PostConstruct
    public void testRedis() {
        redisTemplate.opsForValue().set("myKey", "hello from Spring Boot");
        String value = redisTemplate.opsForValue().get("myKey");
        System.out.println("Redis myKey = " + value);
    }
}
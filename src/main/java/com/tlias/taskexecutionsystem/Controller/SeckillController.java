package com.tlias.taskexecutionsystem.Controller;


import com.tlias.taskexecutionsystem.Service.SeckillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/seckill")
public class SeckillController {

    @Autowired
    private SeckillService service;

    // 初始化商品庫存
    @PostMapping("/init/{productId}/{count}")
    public String init(@PathVariable Long productId, @PathVariable int count) {
        service.initStock(productId, count);
        return "商品 " + productId + " 庫存初始化為：" + count;
    }

    // 秒殺某個商品
    @PostMapping("/{productId}")
    public String seckill(@PathVariable Long productId) {
        boolean success = service.seckill(productId);
        return success ? "秒殺成功" : "庫存不足";
    }
}



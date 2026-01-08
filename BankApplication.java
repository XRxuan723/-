package com.bank;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.gson.GsonAutoConfiguration; // 新增导入

// 排除Gson自动配置，避免创建gsonBuilder Bean
@SpringBootApplication(exclude = GsonAutoConfiguration.class)
@MapperScan("com.bank.mapper") // 扫描Mapper接口
public class BankApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankApplication.class, args);
    }
}
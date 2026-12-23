package com.tradculture;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 传统文化传承平台启动类。
 */
@SpringBootApplication
@MapperScan("com.tradculture.mapper")
public class TradCultureApplication {

    public static void main(String[] args) {
        SpringApplication.run(TradCultureApplication.class, args);
    }
}

package com.cangku;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.cangku")
@MapperScan(basePackages = "com.cangku.mapper")
public class CangkuAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(CangkuAppApplication.class, args);
    }
}
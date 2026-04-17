package com.xianyu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.xianyu.mapper")
public class XianYuApplication {

    public static void main(String[] args) {
        SpringApplication.run(XianYuApplication.class, args);
    }
}

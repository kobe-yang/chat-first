package com.fox.chat.first.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
@MapperScan("com.fox.chat.first.server.dao.mapper")
public class ChatFirstServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChatFirstServerApplication.class, args);
    }

}

package com.itxiaole.letaste;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.itxiaole.letaste.mapper")
@MapperScan("com.itxiaole.letaste.tool")
@SpringBootApplication
public class LeTasteApplication {

    public static void main(String[] args) {
        SpringApplication.run(LeTasteApplication.class, args);
    }

}

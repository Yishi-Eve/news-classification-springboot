package com.stitp.newsclassification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
@SpringBootApplication
@EnableFeignClients
public class NewsClassificationApplication {

    public static void main(String[] args) {

        SpringApplication.run(NewsClassificationApplication.class, args);
    }

}

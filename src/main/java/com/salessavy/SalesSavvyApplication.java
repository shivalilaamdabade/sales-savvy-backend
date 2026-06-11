package com.salessavy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SalesSavvyApplication {
    public static void main(String[] args) {
        SpringApplication.run(SalesSavvyApplication.class, args);
    }
}

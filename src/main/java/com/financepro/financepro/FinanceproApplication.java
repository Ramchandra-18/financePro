package com.financepro.financepro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class FinanceproApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                FinanceproApplication.class,
                args);
    }
}
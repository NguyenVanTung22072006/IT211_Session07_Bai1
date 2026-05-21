package com.bank.digital.transaction;

import com.bank.digital.transaction.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class It211Session07Bai1Application {
    public static void main(String[] args) {
        SpringApplication.run(
                It211Session07Bai1Application.class,
                args
        );
    }

    @Bean
    CommandLineRunner run(TransactionService trasactionService) {
        return args -> {
            trasactionService.processPayment(
                    "123456",
                    500
            );

        };
    }
}
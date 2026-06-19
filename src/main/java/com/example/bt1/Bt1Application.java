package com.example.bt1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Bt1Application {

    public static void main(String[] args) {
        SpringApplication.run(Bt1Application.class, args);
    }

    @Bean
    CommandLineRunner run(MovieTicketJwtUseCase movieTicketJwtUseCase) {
        return args -> movieTicketJwtUseCase.runDemo();
    }
}

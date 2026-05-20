package ru.vikhrenko;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableJpaAuditing
@EnableScheduling
public class StorageApp {
    public static void main(String[] args) {
        System.out.println("Java template is ready");
        SpringApplication.run(StorageApp.class);
    }
}

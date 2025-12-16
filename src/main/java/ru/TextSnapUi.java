package ru;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class TextSnapUi {
    public static void main(String[] args) {
        log.info("TextSnapUi started");
        SpringApplication.run(TextSnapUi.class, args);
    }
}
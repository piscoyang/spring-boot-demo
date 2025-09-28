package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * This is the main entry point for your Spring Boot application.
 * The @SpringBootApplication annotation enables auto-configuration and component scanning.
 */
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        // This line launches the Spring Boot application.
        SpringApplication.run(Application.class, args);
    }
}


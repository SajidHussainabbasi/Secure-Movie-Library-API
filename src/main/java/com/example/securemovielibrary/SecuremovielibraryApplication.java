package com.example.securemovielibrary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Secure Movie Library application.

 * This class bootstraps the Spring Boot application.
 */
@SpringBootApplication
public class SecuremovielibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecuremovielibraryApplication.class, args);
        System.out.println("✅ Secure Movie Library Application started successfully!");
    }
}


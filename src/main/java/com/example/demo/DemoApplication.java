package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Ini adalah anotasi utama yang menandai aplikasi Spring Boot
@SpringBootApplication
public class DemoApplication {

    // Titik awal eksekusi program
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}

package com.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmsApplication {

    public static void main(String[] args) {
        requireEnv("DB_URL");
        requireEnv("DB_USERNAME");
        requireEnv("DB_PASSWORD");
        String secret = requireEnv("JWT_SECRET");
        if (secret.length() < 32) {
            System.err.println("JWT_SECRET must be at least 32 characters.");
            System.exit(1);
        }
        SpringApplication.run(EmsApplication.class, args);
    }

    private static String requireEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            System.err.println("Missing required environment variable: " + name);
            System.exit(1);
            return "";
        }
        return value;
    }
}

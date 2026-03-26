package com.diogotb.gamestore;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GamestoreApplication {

    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.configure()
            .ignoreIfMalformed()
            .ignoreIfMissing()
            .load();

        setSystemPropertyIfPresent("DB_URL", dotenv.get("DB_URL"));
        setSystemPropertyIfPresent("DB_USERNAME", dotenv.get("DB_USERNAME"));
        setSystemPropertyIfPresent("DB_PASSWORD", dotenv.get("DB_PASSWORD"));

        SpringApplication.run(GamestoreApplication.class, args);
    }

    private static void setSystemPropertyIfPresent(String key, String value) {
        if (value != null && !value.isBlank()) {
            System.setProperty(key, value);
        }
    }
}

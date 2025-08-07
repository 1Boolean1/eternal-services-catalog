package com.forever.ritual;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class RitualApplication {

    public static void main(String[] args) {
        SpringApplication.run(RitualApplication.class, args);
    }

}

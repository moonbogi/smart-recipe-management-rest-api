package com.recipemanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing
public class SmartRecipeApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartRecipeApiApplication.class, args);
    }
}

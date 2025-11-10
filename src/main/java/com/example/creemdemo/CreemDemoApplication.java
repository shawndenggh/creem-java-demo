package com.example.creemdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CreemDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CreemDemoApplication.class, args);
    }

}

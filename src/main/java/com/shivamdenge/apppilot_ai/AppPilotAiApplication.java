package com.shivamdenge.apppilot_ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.Instant;

@SpringBootApplication
public class AppPilotAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppPilotAiApplication.class, args);
        System.out.println(Instant.now());
    }

}

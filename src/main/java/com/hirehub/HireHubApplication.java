package com.hirehub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HireHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(HireHubApplication.class, args);

        System.out.println("HireHub is now running on port 8080");
    }
}

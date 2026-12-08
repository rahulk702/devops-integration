package com.devops.integration.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DevopsIntegrationApplication {

    @GetMapping("/dispMsg")
    public String displayMessage() {
        return "Welcome in Devops Integeration with Git, Jenkins, Docker and Kubernetes";
    }

    public static void main(String[] args) {

        SpringApplication.run(DevopsIntegrationApplication.class, args);
    }

}

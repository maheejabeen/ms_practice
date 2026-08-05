package com.klu.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class Eurekaserver1Application {

    public static void main(String[] args) {
        SpringApplication.run(Eurekaserver1Application.class, args);
        System.out.println("Hello World! Eureka Server is running on port 8761");
    }

}
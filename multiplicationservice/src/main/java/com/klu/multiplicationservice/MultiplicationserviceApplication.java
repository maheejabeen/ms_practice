package com.klu.multiplicationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MultiplicationserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MultiplicationserviceApplication.class, args);
		System.out.println("Multiplication Service up and running on port 8082");
	}

}

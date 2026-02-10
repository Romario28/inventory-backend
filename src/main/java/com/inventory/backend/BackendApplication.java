package com.inventory.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);

		System.out.println("\n========================================");
		System.out.println("API: http://localhost:8080");
		System.out.println("Console H2: http://localhost:8080/h2-console");
		System.out.println("========================================\n");
	}

}

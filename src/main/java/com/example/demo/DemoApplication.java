package com.example.demo;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableWebMvc  // Ensures proper JSON serialization/deserialization

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}

package com.java.customer_service;

import org.springframework.boot.SpringApplication;

public class TestApplication {

	public static void main(String[] args) {
		SpringApplication.from(CustomerServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

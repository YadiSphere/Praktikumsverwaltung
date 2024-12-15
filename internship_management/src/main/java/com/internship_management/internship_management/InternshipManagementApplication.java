package com.internship_management.internship_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@ComponentScan(basePackages = "com.internship_management")

public class InternshipManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(InternshipManagementApplication.class, args);
	}

}

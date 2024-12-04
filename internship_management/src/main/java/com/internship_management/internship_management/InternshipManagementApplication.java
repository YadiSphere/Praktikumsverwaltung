package com.internship_management.internship_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"applicationForm"})
public class InternshipManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(InternshipManagementApplication.class, args);
	}

}

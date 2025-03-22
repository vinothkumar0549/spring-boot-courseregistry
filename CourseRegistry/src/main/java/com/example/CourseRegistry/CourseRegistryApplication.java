package com.example.CourseRegistry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//@CrossOrigin(origins = "https://localhost:5500")
//@EntityScan(basePackages = "src/main/java.Entity")
public class CourseRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(CourseRegistryApplication.class, args);
	}

}

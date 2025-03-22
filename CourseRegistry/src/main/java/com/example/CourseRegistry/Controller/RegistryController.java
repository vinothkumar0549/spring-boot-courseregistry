package com.example.CourseRegistry.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.CourseRegistry.Entity.Registry;
import com.example.CourseRegistry.Service.RegistryService;
@CrossOrigin(origins = "*") // Allows requests from any origin
@RestController
//@CrossOrigin(origins = "https://localhost:5500")
public class RegistryController {

	@Autowired
	RegistryService registryService;

	@PostMapping("/courses")
	public void addToEnrolledRepository(@RequestBody Registry r) { // JSON to OBJECT
		System.out.println("request called");
		registryService.addToEnrolledRepository(r);
		System.out.println("request ended");
	}

	@GetMapping("/courses/enrolled")
	public List<Registry> getEnrolledStudents() {
		return registryService.getEnrolledStudents();
	}

}

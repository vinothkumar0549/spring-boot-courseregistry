package com.example.CourseRegistry.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CourseRegistry.Entity.Courses;
import com.example.CourseRegistry.Service.CourseService;
@CrossOrigin(origins = "*") // Allows requests from any origin
@RestController
public class CourseController {

	@Autowired
	CourseService courseService;

	@GetMapping("/courses")
	public List<Courses> getAllCourses() {
		return courseService.getAllCourses();
	}
}
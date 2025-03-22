package com.example.CourseRegistry.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CourseRegistry.Entity.Courses;
import com.example.CourseRegistry.Repository.CourseRepository;

@Service
public class CourseService {

	@Autowired
	CourseRepository courseRepository;

	List<Courses> list = new ArrayList<Courses>();

	public List<Courses> getAllCourses() {
		List<Courses> list = new ArrayList<Courses>();
		courseRepository.findAll().forEach(x -> list.add(x));
		return list;
	}

}

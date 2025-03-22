package com.example.CourseRegistry.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.CourseRegistry.Entity.Registry;
import com.example.CourseRegistry.Repository.EnrolledRepository;
//business logic
@Service
public class RegistryService {

	@Autowired
	EnrolledRepository enrolledRepository;
	
	public void addToEnrolledRepository(@RequestBody Registry r) {
		enrolledRepository.save(r);
		System.out.println("Service returned");
	}
	
	public List<Registry> getEnrolledStudents() {
		List<Registry> list = new ArrayList<Registry>();
		enrolledRepository.findAll().forEach(x->list.add(x));
		return list;
	}
}
 
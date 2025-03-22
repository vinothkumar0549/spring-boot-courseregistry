package com.example.CourseRegistry.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CourseRegistry.Entity.Registry;

public interface EnrolledRepository extends JpaRepository<Registry,Long> {

    
}

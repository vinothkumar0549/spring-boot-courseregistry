package com.example.CourseRegistry.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity

public class Courses {

	@Id
	private Long courseId;
	private String courseName;
	private String mentorName;
	private String courseDuration;

	public Courses() {
		super();

	}

	public Courses(Long courseId, String courseName, String mentorName, String courseDuration) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.mentorName = mentorName;
		this.courseDuration = courseDuration;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getMentorName() {
		return mentorName;
	}

	public void setMentorName(String mentorName) {
		this.mentorName = mentorName;
	}

	public String getCourseDuration() {
		return courseDuration;
	}

	public void setCourseDuration(String courseDuration) {
		this.courseDuration = courseDuration;
	}

}

package com.example.demo.services.interfaces;

import com.example.demo.model.Course;

public interface CourseService {
	
	public void saveCourse(Course course); 
	public Course findByName(String name);
}

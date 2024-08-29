package com.example.demo.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Course;
import com.example.demo.repositories.CourseRepository;
import com.example.demo.services.interfaces.CourseService;

@Service
public class CourseServiceImp implements CourseService {

	@Autowired
	private CourseRepository courseRepository;

	@Override
	public void saveCourse(Course course) {
		courseRepository.save(course);
		
	}

	@Override
	public Course findByName(String name) {
		
		return  courseRepository.findByName(name);
	}
	
}

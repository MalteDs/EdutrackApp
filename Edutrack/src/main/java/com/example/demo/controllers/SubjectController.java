package com.example.demo.controllers;

import com.example.demo.services.interfaces.SubjectService;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Subject;


    
@RestController
@RequestMapping("/api")

public class SubjectController {

    @Autowired
    SubjectService subjectService;

    @GetMapping("/subjects")
	public List<Subject>  showSubjects() {
		return subjectService.showAllSubjects();
	}
	 
	@GetMapping("/subject/{name}")
	public Subject  showOneSubject(@PathVariable("name") String name) {
		return subjectService.findByName(name);
	}
    
}

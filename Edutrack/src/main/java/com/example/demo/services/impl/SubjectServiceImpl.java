package com.example.demo.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.Subject;
import com.example.demo.repositories.SubjectRepository;
import com.example.demo.services.interfaces.SubjectService;

public class SubjectServiceImpl implements SubjectService{

	@Autowired
	private SubjectRepository subjectRepo;
	
	@Override
	public List<Subject> showAllSubjects() {
		return subjectRepo.findAll();
	}

	@Override
	public Subject findByName(String name) {
		// TODO Auto-generated method stub
		return subjectRepo.findByName(name);
	}

	@Override
	public void save(Subject subject) {
		// TODO Auto-generated method stub
		subjectRepo.save(subject);
	}

	@Override
	public void delete(Subject subject) {
		// TODO Auto-generated method stub
		subjectRepo.delete(subject);
	}


}

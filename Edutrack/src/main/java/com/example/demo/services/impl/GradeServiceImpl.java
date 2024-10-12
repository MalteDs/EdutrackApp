package com.example.demo.services.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Grade;
import com.example.demo.repositories.GradeRepository;
import com.example.demo.services.interfaces.GradeService;

@Service
public class GradeServiceImpl implements GradeService{
	
	@Autowired
	private GradeRepository gradeRepository;

	@Override
	public void assigGrade(Grade grade) {
		gradeRepository.save(grade);
	}

	@Override
	public BigDecimal findGradeStudentSubject(Integer studentId, Integer subjectId) {
		// TODO Auto-generated method stub
		return gradeRepository.findGradeByStudentSubject(studentId, subjectId);
	}

	@Override
	public List<BigDecimal> findAllGradeStudent(Integer studentId) {
		return gradeRepository.findAllGradeByStudent(studentId);
	}

	@Override
	public void updateGradeStudentSubject(Integer studentId, Integer subjectId, BigDecimal newGrade) {
		Grade gradeStudent= gradeRepository.getGradeStudenSubject(studentId, subjectId);
		gradeStudent.setFinalGrade(newGrade);
		assigGrade(gradeStudent);
	}
	
	
	

}
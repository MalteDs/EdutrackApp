package com.example.demo.services.impl;

import java.math.BigDecimal;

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
	public void assignFinalGrade(Grade grade) {
		gradeRepository.save(grade);
	}

	@Override
    public BigDecimal findGradeByUserId(String userId) {
        return gradeRepository.findGradeByUser_Id(userId);
    }

    @Override
    public BigDecimal findGradeByStudent(String studentName) {
        return gradeRepository.findGradeByUser_Id(studentName);
    }

}

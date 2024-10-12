package com.example.demo.services.interfaces;

import java.math.BigDecimal;
import java.util.List;

import com.example.demo.model.Grade;

public interface GradeService {
	void assigGrade(Grade grade);
	BigDecimal findGradeStudentSubject(Integer studentId, Integer subjectId);
	List<BigDecimal> findAllGradeStudent(Integer studentId);
	void updateGradeStudentSubject(Integer studentId, Integer subjectId, BigDecimal newGrade);
}

package com.example.demo.services.interfaces;

import java.math.BigDecimal;

import com.example.demo.model.Grade;

public interface GradeService {
	void assignFinalGrade(Grade grade);
    BigDecimal findGradeByUserId(Integer userId);
    BigDecimal findGradeByStudent(String studentName);
}

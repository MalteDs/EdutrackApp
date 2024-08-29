package com.example.demo.services.interfaces;

import java.math.BigDecimal;

import com.example.demo.model.Grade;

public interface GradeService {
	public void assignFinalGrade(Grade grade);
	public BigDecimal findGradeByStudent(String name);
}

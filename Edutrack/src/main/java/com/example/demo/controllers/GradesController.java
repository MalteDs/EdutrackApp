package com.example.demo.controllers;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Grade;

import com.example.demo.services.interfaces.GradeService;
import com.example.demo.DTO.GradeDTO;

@RestController
@RequestMapping("/api")
public class GradesController{
	
	@Autowired
	GradeService gradeService;
	
	@GetMapping("grade/student/subject")
	public BigDecimal gradeStudenOneSubject(@RequestParam("idS") Integer idS, @RequestParam("idSubject") Integer idSubject) { 
		return gradeService.findGradeStudentSubject(idS, idSubject);
	 }
	 
	@GetMapping("grade/student/{id}")
	public List<GradeDTO> allGradesStuden(@PathVariable("id") Integer id) {
		List<Grade> studentGrades=gradeService.findAllGradeStudent(id);
		return studentGrades.stream()
	                .map(grade -> {
	                    GradeDTO dto = new GradeDTO();
	                    dto.setStudent(grade.getUser().getName());
	                    dto.setObservations(grade.getObservations());
	                    dto.setGrade(grade.getFinalGrade());
	                    dto.setSubject(grade.getSubjectGrade().getName());
	                    dto.setPass(grade.getFinalGrade().compareTo(grade.getSubjectGrade().getMinimumPassingGrade())>=0  );
	                    return dto;
	                })
	                .collect(Collectors.toList());
		 
	}
	 
	
	 
	 
}
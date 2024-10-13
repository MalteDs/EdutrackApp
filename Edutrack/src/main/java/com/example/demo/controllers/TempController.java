package com.example.demo.controllers;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Schedule;
import com.example.demo.model.Subject;
import com.example.demo.services.interfaces.GradeService;
import com.example.demo.services.interfaces.ScheduleService;
import com.example.demo.services.interfaces.SubjectService;

@RestController
@RequestMapping("/api")
public class TempController {
	
	@Autowired
	GradeService gradeService;
	
	@Autowired
	ScheduleService scheduleService;
	
	@Autowired
	SubjectService subjectService;
	
	 @GetMapping("/hello")
	    public String sayHello() {
	        return "Hello, World!";
	    }
	 
	 @GetMapping("/subjects")
	    public List<Subject>  showSubjects() {
		 return subjectService.showAllSubjects();
	    }
	 
	 @GetMapping("/subject/{name}")
	    public Subject  showOneSubject(@PathVariable("name") String name) {
		 return subjectService.findByName(name);
	    }
	 
	 @GetMapping("/schedule/teacher/{id}")
	 public List<Schedule> shecduleTeacher(@PathVariable("id") Integer id){
		return scheduleService.getScheduleByTeacher(id); 
	 }
	 
	 @GetMapping("schedule/course/{id}")
	 public List<Schedule> scheduleCourse(@PathVariable("id") Integer id){
		 return scheduleService.getScheduleByCourse(id);
	 }
	 
	 @GetMapping("grade/student/subject")
	 public BigDecimal gradeStudenOneSubject(@RequestParam Integer idS, @RequestParam Integer idSubject) {
		 return gradeService.findGradeStudentSubject(idS, idSubject);
	 }
	 
	 @GetMapping("grade/student/{id}")
	 public  List<BigDecimal> gradeStudenbySubject(@PathVariable("id") Integer idS) {
		 return gradeService.findAllGradeStudent(idS);
	 }
	 
	 
}

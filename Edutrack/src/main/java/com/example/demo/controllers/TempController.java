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
	 public List<ScheduleDTO> shecduleTeacher(@PathVariable("id") Integer id){
		 List<Schedule> schedules=scheduleService.getScheduleByTeacher(id);
		 
		 return schedules.stream()
	                .map(schedule -> {
	                    ScheduleDTO dto = new ScheduleDTO();
	                    dto.setStartTime(schedule.getStartTime());
	                    dto.setEndTime(schedule.getEndTime());
	                    dto.setClassroom(schedule.getClassroom());
	                    dto.setDays(schedule.getDays());
	                    dto.setCourse(schedule.getCourse().getName()); 
	                    dto.setSubject(schedule.getSubject().getName());
	                    dto.setUserCourse(schedule.getUserCourse().getName()); 
	                    return dto;
	                })
	                .collect(Collectors.toList());


	 }
	 
	 @GetMapping("schedule/course/{id}")
	 public List<ScheduleDTO> scheduleCourse(@PathVariable("id") Integer id){
		 List<Schedule> schedules=scheduleService.getScheduleByCourse(id);
		 
		 return schedules.stream()
	                .map(schedule -> {
	                    ScheduleDTO dto = new ScheduleDTO();
	                    dto.setStartTime(schedule.getStartTime());
	                    dto.setEndTime(schedule.getEndTime());
	                    dto.setClassroom(schedule.getClassroom());
	                    dto.setDays(schedule.getDays());
	                    dto.setCourse(schedule.getCourse().getName()); 
	                    dto.setSubject(schedule.getSubject().getName());
	                    dto.setUserCourse(schedule.getUserCourse().getName()); 
	                    return dto;
	                })
	                .collect(Collectors.toList());
		 
	 }
	 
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

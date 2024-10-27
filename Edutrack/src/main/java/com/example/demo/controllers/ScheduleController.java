package com.example.demo.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.ScheduleDTO;
import com.example.demo.model.Schedule;
import com.example.demo.services.interfaces.ScheduleService;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {
    @Autowired
	ScheduleService scheduleService;
     
	@GetMapping("/teacher/{id}")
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
	 
	 @GetMapping("course/{id}")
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
}

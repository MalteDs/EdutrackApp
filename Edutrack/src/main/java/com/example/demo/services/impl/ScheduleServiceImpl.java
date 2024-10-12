package com.example.demo.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.Schedule;
import com.example.demo.repositories.ScheduleRepository;
import com.example.demo.services.interfaces.ScheduleService;

public class ScheduleServiceImpl implements ScheduleService{

	@Autowired
    private ScheduleRepository scheduleRepo;


	@Override
	public void createSchedule(Schedule newSchedule) {
		// TODO Auto-generated method stub
		String startTime=newSchedule.getStartTime();
		String endTime=newSchedule.getEndTime();
		if(validateHour(startTime, endTime)) {
			scheduleRepo.save(newSchedule);
		}
		else {
			throw new IllegalArgumentException("La hora de fin no puede "
					+ "ser menor a la hora de inicio.");
		}
	}
	
	private boolean validateHour(String startTime, String endTime) {
		String[] hourS=startTime.split(":");
		String[] hourE=endTime.split(":");
		int startHour=Integer.parseInt(hourS[0]);
		int endHour=Integer.parseInt(hourE[0]);
		int startMin=Integer.parseInt(hourS[1]);
		int endMin=Integer.parseInt(hourE[1]);
		return 	(startHour < endHour) || 
				(startHour == endHour && startMin < endMin);
	}
	
	@Override
	public List<Schedule> getScheduleByTeacher(Integer teacherID) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Schedule> getScheduleByCourse(Integer courseID) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Schedule getScheduleByID(Integer scheduleID) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setTeacherFromSchedule(Integer scheduleID, Integer newteacherID) {
		// TODO Auto-generated method stub
		
	}


	
}
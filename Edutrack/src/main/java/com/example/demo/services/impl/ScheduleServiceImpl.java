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
	public List<Schedule> showAllSchedules() {
		// TODO Auto-generated method stub
		return scheduleRepo.findAll();
	}
	
	
	
	

}

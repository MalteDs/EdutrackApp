package com.example.demo.services.impl;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.Course;
import com.example.demo.model.User;
import com.example.demo.repositories.CourseRepository;
import com.example.demo.repositories.ScheduleRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.interfaces.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CourseRepository courseRepo;
    
    @Autowired
    private ScheduleRepository scheduleRepo;

    @Override
    public void saveUser(User user) {
        userRepository.save(user);
    }

    @Override
    public User findByUsername(String name) {
        return userRepository.findByUsername(name);
    }

    @Override
    public User authenticateUser(String username, String password) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'authenticateUser'");
    }

	@Override
	public void assignScheduleTeacher(String name,String scheduleId) {
		
	}

	@Override
	public void assignCourseStudent(String name,String courseName) {
		User usertemp=findByUsername(name);
		Course course=courseRepo.findByName(courseName);
		usertemp.setCourse(course);
	}

	@Override
	public void logout() {
		// TODO Auto-generated method stub
	}
    
}

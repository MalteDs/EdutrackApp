package com.example.demo.services.impl;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.Course;
import com.example.demo.model.User;
import com.example.demo.repositories.CourseRepository;
import com.example.demo.repositories.ScheduleRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.repositories.UserRoleRepository;
import com.example.demo.services.interfaces.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserRoleRepository userRoleRepository;
    
    @Autowired
    private CourseRepository courseRepo;
    
    @Autowired
    private ScheduleRepository scheduleRepo;

    
    /*
	 * Manage User
	 */
    @Override
    public void createUser(User user) {
        userRepository.save(user);
    }
    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
	@Override
	public void UpdateUser(String username) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void deleteUser(String username) {
		// TODO Auto-generated method stub
	}
	
	
	/*
	 * Manage sesion
	 */
    @Override
    public User authenticateUser(String username, String password) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'authenticateUser'");
    }
	@Override
	public void logout() {
		// TODO Auto-generated method stub
	}
	
	/*
	 * Manage Students
	 */
	@Override
	public void assignCourseStudent(String name,String courseName) {
		User usertemp=findByUsername(name);
		Course course=courseRepo.findByName(courseName);
		usertemp.setCourse(course);
	}

	/*
	 * Manage User-Rol
	 */
	@Override
	public void assignRole(String username) {
		
	}
	@Override
	public void deleteRole(String username) {
		// TODO Auto-generated method stub
	}
	@Override
	public User findByRole(String name) {
		// TODO Auto-generated method stub
		return null;
	}
}

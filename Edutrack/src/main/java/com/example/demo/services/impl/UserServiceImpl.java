package com.example.demo.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.Course;
import com.example.demo.exeptions.IllegalArgumentException;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.model.Userrole;
import com.example.demo.repositories.CourseRepository;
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

    @Override
    public void createUser(User user) {
        userRepository.save(user);
    }
	
    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
	
	@Override
	public void UpdateUser (String username, User updatedUser) {

    User existingUser = findByUsername(username);
		if (existingUser != null) {

			existingUser.setName(updatedUser.getName());
			existingUser.setId(updatedUser.getId());
			existingUser.setCourse(updatedUser.getCourse());
			existingUser.setIdentificationNumber(updatedUser.getIdentificationNumber());
			existingUser.setBirthdate(updatedUser.getBirthdate());
			existingUser.setGrades(updatedUser.getGrades());
			existingUser.setPassword(updatedUser.getPassword());
			existingUser.setUsername(updatedUser.getUsername());

			userRepository.save(existingUser);
		}else {
			throw new IllegalArgumentException("Not found the user in the BD");
		}
	}

	@Override
	public void deleteUser(String username) {
		User user = findByUsername(username);
		if (user != null) {
			userRepository.deleteById(user.getId());
		}
	}
	
	
	/*
	 * Manage sesion
	 */
    @Override
    public boolean authenticateUser(String username, String password) {
    	try {
        	User authUser=findByUsername(username);
        	if(authUser.getPassword().equals(password)) {
        		return true;
        	}
    	}
    	catch(Exception e){
    		
    	}
    	return false;
    }
	@Override
	public void logout() {
	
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
	public void assignRole(Userrole userRole) {
		userRoleRepository.save(userRole);
	}
	@Override
	public void deleteRole(Userrole userRole) {
		userRoleRepository.delete(userRole);
	}
	@Override
	public List<User> findByRole(Role rolName) {
		List<Userrole> userRolList = userRoleRepository.findByRoleRole(rolName);
		List<User> userList = new ArrayList<User>();
		
		for (Userrole userRol : userRolList) {
			userList.add(userRol.getUserCourse());
		}
		return userList;
	}


}

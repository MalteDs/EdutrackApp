package com.example.demo.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.model.Course;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.model.Userrole;
import com.example.demo.repositories.CourseRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.repositories.UserRoleRepository;
import com.example.demo.services.interfaces.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService, UserDetailsService{

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserRoleRepository userRoleRepository;
    
    @Autowired
    private CourseRepository courseRepo;
    
    /*
	 * Manage User
	 */
    @Override
    public void createUser(User user) {
    	boolean isValid=registerUser(user.getUsername(),user.getPassword());
    	if (isValid) {
    		userRepository.save(user);
    	} 
    }
    private boolean registerUser(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        if (password == null || password.trim().isEmpty()) {
        	return false;
        }
        if (userRepository.findByUsername(username) != null) {
        	return false;
        }
        return true;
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
        User user = userRepository.findByUsername(username);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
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
	public void assignRole(Userrole userRole) {
		userRoleRepository.save(userRole);
	}
	@Override
	public void deleteRole(Userrole userRole) {
		// TODO Auto-generated method stub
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
	
	
	 @Autowired
	    private PasswordEncoder passwordEncoder;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	   


	    
}

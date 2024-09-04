package com.example.demo.services.interfaces;


import com.example.demo.model.User;

public interface UserService {
    
    public void saveUser(User user);
    public User findByUsername(String name);
    public User authenticateUser(String username, String password);
    public void assignScheduleTeacher(String name,String scheduleId);
    public void assignCourseStudent(String name,String CourseName);
    public void logout();
}

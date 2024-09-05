package com.example.demo.services.interfaces;


import com.example.demo.model.User;

public interface UserService {
    //Manage user
    public void createUser(User user);
    public User findByUsername(String name);
    public void UpdateUser(String username);
    public void deleteUser(String username);
    
    
    //Manage sesion
    public User authenticateUser(String username, String password);
    public void logout();
    
    //Manage Students
    public void assignCourseStudent(String name,String CourseName);
    
    //Manage User-Rol
    public void assignRole(String username);
    public void deleteRole(String username);
    public User findByRole(String name);
}

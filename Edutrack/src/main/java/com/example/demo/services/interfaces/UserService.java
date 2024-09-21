package com.example.demo.services.interfaces;


import java.util.List;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.model.Userrole;

public interface UserService {
    //Manage user
    public void createUser(User user);
    public User findByUsername(String name);
    public void UpdateUser(String username, User user);
    public void deleteUser(String username);
    
    
    //Manage sesion
    public boolean authenticateUser(String username, String password);
    public void logout();
    
    //Manage Students
    public void assignCourseStudent(String name,String CourseName);
    
    //Manage User-Rol
    public void assignRole(Userrole userRole);
    public void deleteRole(Userrole userRole);
    public List<User> findByRole(Role rolName);
}

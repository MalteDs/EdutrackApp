package com.example.demo.services.interfaces;

import java.util.List;
import java.util.UUID;
import java.time.LocalDate;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.model.Userrole;

public interface UserService {
    // Manage user
    public User findByUsername(String name);
<<<<<<< HEAD
    public void UpdateUser(String username, User user);
=======
    public void updateUser(User updatedUser);
>>>>>>> main
    public void deleteUser(String username);

    // Manage session (authentication)
    public boolean authenticateUser(String username, String password);
    void registerUser(String username, String password, String name, String identificationNumber, LocalDate birthdate, String courseName);
    public void logout();

    // Manage Students
    public void assignCourseStudent(String name, String courseName);

    // Manage User-Role
    public void assignRole(Userrole userRole);
    public void deleteRole(Userrole userRole);
    public List<User> findByRole(Role roleName);
}

package com.example.demo.services.impl;

import com.example.demo.model.Course;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.model.Userrole;
import com.example.demo.repositories.CourseRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.repositories.UserRoleRepository;
import com.example.demo.services.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserRoleRepository userRoleRepository;

    @Mock
    private CourseRepository courseRepo;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        // Inicializa los mocks y las inyecciones
        MockitoAnnotations.openMocks(this);
    }

    /*
     * Test para createUser()
     */
    @Test
    void createUser_ShouldSaveUser() {
        // Arrange
        User user = new User();
        when(userRepository.save(user)).thenReturn(user);

        // Act
        userService.createUser(user);

        // Assert
        verify(userRepository, times(1)).save(user);
    }

    /*
     * Test para findByUsername()
     */
    @Test
    void findByUsername_ShouldReturnUser() {
        // Arrange
        String username = "testuser";
        User user = new User();
        when(userRepository.findByUsername(username)).thenReturn(user);

        // Act
        User result = userService.findByUsername(username);

        // Assert
        assertEquals(user, result);
        verify(userRepository, times(1)).findByUsername(username);
    }

    /*
     * Test para UpdateUser()
     */
    @Test
    void updateUser_NotImplemented() {
        // Act
        userService.UpdateUser("testuser");

        // No hay implementación todavía
    }

    /*
     * Test para deleteUser()
     */
    @Test
    void deleteUser_NotImplemented() {
        // Act
        userService.deleteUser("testuser");

        // No hay implementación todavía
    }

    /*
     * Test para authenticateUser()
     */
    @Test
    void authenticateUser_ShouldReturnTrueWhenCredentialsAreCorrect() {
        // Arrange
        String username = "testuser";
        String password = "password123";
        User user = new User();
        user.setPassword(password);
        when(userRepository.findByUsername(username)).thenReturn(user);

        // Act
        boolean result = userService.authenticateUser(username, password);

        // Assert
        assertTrue(result);
    }

    @Test
    void authenticateUser_ShouldReturnFalseWhenCredentialsAreIncorrect() {
        // Arrange
        String username = "testuser";
        String password = "password123";
        User user = new User();
        user.setPassword("wrongpassword");
        when(userRepository.findByUsername(username)).thenReturn(user);

        // Act
        boolean result = userService.authenticateUser(username, password);

        // Assert
        assertFalse(result);
    }

    /*
     * Test para assignCourseStudent()
     */
    @Test
    void assignCourseStudent_ShouldAssignCourseToUser() {
        // Arrange
        String username = "testuser";
        String courseName = "Math";
        User user = new User();
        Course course = new Course();
        when(userRepository.findByUsername(username)).thenReturn(user);
        when(courseRepo.findByName(courseName)).thenReturn(course);

        // Act
        userService.assignCourseStudent(username, courseName);

        // Assert
        assertEquals(course, user.getCourse());
        verify(userRepository, times(1)).findByUsername(username);
        verify(courseRepo, times(1)).findByName(courseName);
    }

    /*
     * Test para assignRole()
     */
    @Test
    void assignRole_ShouldSaveUserRole() {
        // Arrange
        Userrole userRole = new Userrole();
        when(userRoleRepository.save(userRole)).thenReturn(userRole);

        // Act
        userService.assignRole(userRole);

        // Assert
        verify(userRoleRepository, times(1)).save(userRole);
    }

    /*
     * Test para deleteRole()
     */
    @Test
    void deleteRole_ShouldDeleteUserRole() {
        // Arrange
        Userrole userRole = new Userrole();

        // Act
        userService.deleteRole(userRole);

        // Assert
        verify(userRoleRepository, times(1)).delete(userRole);
    }

    /*
     * Test para findByRole()
     */
    @Test
    void findByRole_ShouldReturnUsersWithRole() {
        // Arrange
        Role role = new Role();
        Userrole userRole = new Userrole();
        userRole.setUserCourse(new User());
        List<Userrole> userRoleList = new ArrayList<>();
        userRoleList.add(userRole);

        when(userRoleRepository.findByRoleRole(role)).thenReturn(userRoleList);

        // Act
        List<User> result = userService.findByRole(role);

        // Assert
        assertEquals(1, result.size());
        verify(userRoleRepository, times(1)).findByRoleRole(role);
    }
}

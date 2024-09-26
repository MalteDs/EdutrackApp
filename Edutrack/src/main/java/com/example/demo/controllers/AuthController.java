package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.User;
import com.example.demo.services.interfaces.UserService;

import java.time.LocalDate;
import java.util.List;

@Controller
public class AuthController {

    // Página de inicio de sesión
    @GetMapping("/login")
    public String login(User user, Model model) {
        return "auth/login"; 
    }

    // Página de registro de usuario
    @GetMapping("/register")
    public String register() {
        return "auth/register"; 
    }

    @Autowired
    private UserService userService;
    // Crear un usuario (método POST)
    @PostMapping("/register")
    @PreAuthorize("hasRole('MANAGE_USERS')")
    public ResponseEntity<String> registerUser(
        @RequestParam String username,
        @RequestParam String password,
        @RequestParam String name,
        @RequestParam String identificationNumber,
        @RequestParam String birthdate  // Formato esperado: YYYY-MM-DD
        ) {

        try {
            LocalDate birthDateParsed = LocalDate.parse(birthdate);
            userService.registerUser(username, password, name, identificationNumber, birthDateParsed, "");
            return new ResponseEntity<>("Usuario registrado exitosamente", HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Ocurrió un error al registrar el usuario", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getAll")
    @PreAuthorize("hasRole('MANAGE_USERS')")
    public ResponseEntity<List<User>> getAllUsers() {
        try {
            List<User> users = userService.findAllUsers();
            return new ResponseEntity<>(users, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/findByUsername")
    @PreAuthorize("hasRole('MANAGE_USERS')")
    public ResponseEntity<User> getUserByUsername(@RequestParam String username) {
        try {
            User user = userService.findByUsername(username);
            if (user != null) {
                return new ResponseEntity<>(user, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}

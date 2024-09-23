package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.model.User;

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
}

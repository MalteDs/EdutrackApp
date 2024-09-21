package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    // Página de inicio de sesión
    @GetMapping("/login")
    public String login() {
        return "auth/login"; 
    }

    // Página de registro de usuario
    @GetMapping("/register")
    public String register() {
        return "auth/register"; 
    }
}

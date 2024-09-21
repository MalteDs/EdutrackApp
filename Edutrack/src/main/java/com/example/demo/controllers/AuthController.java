package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    // Controlador para la página de inicio
    @GetMapping("/")
    public String index() {
        return "index"; 
    }

    // Controlador para la página de login
    @GetMapping("/login")
    public String login() {
        return "auth/login"; 
    }
}

package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class AdminController {

    // Página principal para listar usuarios y roles
    @GetMapping("/admin/users")
    public String listUsers(Model model) {
        // model.addAttribute("users", mockUserData());
        // model.addAttribute("roles", mockRoleData());

        return "admin/user_management"; 
    }



    // Página para la gestión de roles y permisos
    @GetMapping("/admin/roles")
    public String listRoles(Model model) {
        // Agregar datos simulados para roles y permisos si es necesario
        // model.addAttribute("roles", mockRoleData());
        // model.addAttribute("permissions", mockPermissionData());

        return "admin/role_management";
    }


}

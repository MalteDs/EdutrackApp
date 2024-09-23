package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.services.interfaces.UserService;
import com.example.demo.services.interfaces.RoleService;

import java.util.List;
import com.example.demo.model.User;
import com.example.demo.model.Role;
@Controller
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;



    @GetMapping("/admin/users")
public String listUsers(Model model) {
    List<User> users = userService.getAllUsersWithRoles();
    List<Role> roles = roleService.getAllRoles();

    model.addAttribute("users", users);
    model.addAttribute("roles", roles);
    model.addAttribute("title", "Gestión de Usuarios");
    return "admin/user_management"; 
}




    // Página para la gestión de roles y permisos
    @GetMapping("/admin/roles")
    public String listRoles(Model model) {
        List<Role> roles = roleService.getAllRoles();
        model.addAttribute("roles", roles);
        model.addAttribute("title", "Gestión de Roles");
        return "admin/role_management";
    }


}

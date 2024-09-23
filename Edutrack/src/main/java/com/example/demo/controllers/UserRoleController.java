package com.example.demo.controllers;

import com.example.demo.model.Permission;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.model.Userrole;
import com.example.demo.model.UserroleId;
import com.example.demo.services.impl.UserServiceImpl;
import com.example.demo.services.interfaces.PermissionService;
import com.example.demo.services.interfaces.RoleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userroles")
public class UserRoleController {

    @Autowired
    private UserServiceImpl userService;

    @Autowired
    private RoleService roleService;

    // Asignar un rol a un usuario
    @PostMapping("/assign")
    public ResponseEntity<String> assignRole(
            @RequestParam String username, 
            @RequestParam String roleName) {
        try {
            User user = userService.findByUsername(username);
            Role role = roleService.findByName(roleName);

            if (user == null || role == null) {
                return new ResponseEntity<>("Usuario o rol no encontrado", HttpStatus.NOT_FOUND);
            }

            Userrole userRole = new Userrole();
            UserroleId userRoleId = new UserroleId();
            userRoleId.setUserCourseId(user.getId()); // ID del usuario
            userRoleId.setRoleId(role.getId()); // ID del rol
            userRole.setId(userRoleId);
            userRole.setUser(user);
            userRole.setRole(role);


            userService.assignRole(userRole);
            return new ResponseEntity<>("Rol asignado exitosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al asignar rol: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Eliminar un rol de un usuario
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteRole(
            @RequestParam String username, 
            @RequestParam String roleName) {
        try {
            User user = userService.findByUsername(username);
            Role role = roleService.findByName(roleName);

            if (user == null || role == null) {
                return new ResponseEntity<>("Usuario o rol no encontrado", HttpStatus.NOT_FOUND);
            }

            
            Userrole userRole = new Userrole();
            UserroleId userRoleId = new UserroleId();
            //userRoleId.setUserCourseId(user.getId()); // ID del usuario
            userRoleId.setRoleId(role.getId()); // ID del rol
            userRole.setId(userRoleId);
            userRole.setUser(user);
            userRole.setRole(role);



            userService.deleteRole(userRole);
            return new ResponseEntity<>("Rol eliminado exitosamente", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error al eliminar rol: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Encontrar usuarios por rol
    @GetMapping("/byRole")
    public ResponseEntity<List<User>> findByRole(@RequestParam String roleName) {
        try {
            Role role = roleService.findByName(roleName);

            if (role == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            List<User> users = userService.findByRole(role);
            return new ResponseEntity<>(users, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

package com.example.demo.controllers;

import com.example.demo.model.Role;
import com.example.demo.model.Permission;
import com.example.demo.model.Rolepermission;
import com.example.demo.model.RolepermissionId;
import com.example.demo.model.User;
import com.example.demo.services.interfaces.PermissionService;
import com.example.demo.services.interfaces.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private PermissionService permissionService;


    // Crear un nuevo permiso
    @GetMapping("/createPermission")
    public ResponseEntity<String> createPermission(
            @RequestParam String name, 
            @RequestParam String description) {
        try {
            // Crear el objeto Permission
            Permission permission = new Permission();
            permission.setName(name);
            permission.setDescription(description);

            // Guardar el permiso utilizando el servicio
            permissionService.savePermission(permission);

            return new ResponseEntity<>("Permiso creado exitosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear el permiso: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Endpoint para asociar un permiso a un rol
    @PostMapping("/assignPermission")
    public ResponseEntity<String> assignPermissionToRole(
            @RequestParam String roleName, 
            @RequestParam String permissionName) {
        try {
            Role role = roleService.findByName(roleName);
            Permission permission = permissionService.findByName(permissionName);

            if (role == null || permission == null) {
                return new ResponseEntity<>("Rol o permiso no encontrado", HttpStatus.NOT_FOUND);
            }

            // Crear la clave compuesta
            RolepermissionId rolePermissionId = new RolepermissionId();
            /*rolePermissionId.setRoleId(role.getId());
            rolePermissionId.setPermissionId(permission.getId());*/

            // Crear la relación entre el rol y el permiso
            Rolepermission rolePermission = new Rolepermission();
            rolePermission.setId(rolePermissionId);
            rolePermission.setRole(role);
            rolePermission.setPermissions(permission);

            // Guardar la relación
            roleService.addPermission(rolePermission);

            return new ResponseEntity<>("Permiso asignado exitosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al asignar permiso: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    // Endpoint para obtener todos los roles
    @GetMapping("/getAllRoles")
    public ResponseEntity<List<Role>> getAllRoles() {
        try {
            List<Role> roles = roleService.showAllRoles();
            return new ResponseEntity<>(roles, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Endpoint para buscar un rol por nombre
    @PostMapping("/findByName")
    public ResponseEntity<Role> getRoleByName(@RequestParam String name) {
        try {
            Role role = roleService.findByName(name);
            if (role == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(role, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Endpoint para crear un nuevo rol
    @PostMapping("/createRole")
    public ResponseEntity<String> createRole(@RequestParam String name) {
        try {
            Role role = new Role();
            role.setName(name);
            roleService.saveRole(role);
            return new ResponseEntity<>("Rol creado exitosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear el rol", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Endpoint para eliminar un rol
    @PostMapping("/deleteRole")
    public ResponseEntity<String> deleteRole(@RequestParam Integer id) {
        try {
            Role role = new Role();
            role.setId(id);
            roleService.delete(role);
            return new ResponseEntity<>("Rol eliminado exitosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar el rol", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
/*
    // Endpoint para agregar permiso a un rol
    @PostMapping("/addPermission")
    public ResponseEntity<String> addPermissionToRole(
        @RequestParam String roleName,
        @RequestParam String permissionName) {

        Role role = roleService.findByName(roleName);
        Permission permission = permissionService.findByName(permissionName); // Asegúrate de que esto esté correcto

        if (role == null || permission == null) {
            return new ResponseEntity<>("Rol o permiso no encontrado", HttpStatus.NOT_FOUND);
        }

        // Lógica para agregar permiso al rol
        roleService.addPermission(new Rolepermission(role, permission)); // Asumiendo que tienes un constructor en Rolepermission

        return new ResponseEntity<>("Permiso agregado al rol exitosamente", HttpStatus.OK);
    }


    // Endpoint para buscar roles por permiso
    @PostMapping("/searchRoleByPermission")
    public ResponseEntity<List<Rolepermission>> searchRoleByPermission(@RequestParam Integer permissionId) {
        try {
            Permission permission = new Permission();
            permission.setId(permissionId);

            List<Rolepermission> roles = roleService.searchRolebyPermission(permission);
            return new ResponseEntity<>(roles, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Endpoint para obtener permisos de un usuario
    @PostMapping("/getUserPermissions")
    public ResponseEntity<List<Permission>> getUserPermissions(@RequestParam String userId) {
        try {
            User user = new User();
            user.setId(userId);

            List<Permission> permissions = roleService.getUserPermissions(user);
            return new ResponseEntity<>(permissions, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }*/
}

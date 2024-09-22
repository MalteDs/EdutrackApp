package com.example.demo.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Role;
import com.example.demo.model.Rolepermission;
import com.example.demo.model.User;
import com.example.demo.model.Permission;
import com.example.demo.repositories.PermissionRepository;
import com.example.demo.repositories.RoleRepository;
import com.example.demo.repositories.RolepermissionRepository;
import com.example.demo.services.interfaces.RoleService;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository rolRepo;

    @Autowired
    private RolepermissionRepository rolPermissionRepo;
    
    @Autowired
    private PermissionRepository permissionRepository;

    @Override
    public List<Role> showAllRoles() {
        return rolRepo.findAll();
    }

    @Override
    public Role findByName(String name) {
        return rolRepo.findByName(name);
    }

    @Override
    public void saveRole(Role rol) {
        rolRepo.save(rol);
    }

    @Override
    public void delete(Role rol) {
        rolRepo.delete(rol);
    }

    @Override
    public void addPermission(Rolepermission rolPer) {
        rolPermissionRepo.save(rolPer);
    }


    @Override
    public List<Rolepermission> searchRolebyPermission(Permission permission) {
        return rolPermissionRepo.findByPermission(permission);
    }

    @Override
    public List<Rolepermission> findByRole(Role roleRole) {
        return rolPermissionRepo.findByRole(roleRole);
    }

	@Override
	public List<Permission> getUserPermissions(User user) {
		// TODO Auto-generated method stub
		return permissionRepository.findByUser(user.getId());
	}
}
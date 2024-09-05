package com.example.demo.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.Permission;
import com.example.demo.model.Role;
import com.example.demo.model.Rolepermission;
import com.example.demo.repositories.RoleRepository;
import com.example.demo.repositories.RolepermissionRepository;
import com.example.demo.services.interfaces.RoleService;

public class RoleServiceImpl implements RoleService {

	@Autowired
	private RoleRepository rolRepo;
	
	@Autowired
	private RolepermissionRepository rolPermissionRepo;
	
	
	@Override
	public List<Role> showAllRoles() {
		// TODO Auto-generated method stub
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
	public List<Rolepermission> searchRolebyPermission(Permission permissionsPermissions) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Rolepermission> findByRoleRole(Role roleRole) {
		// TODO Auto-generated method stub
		return null;
	}

}

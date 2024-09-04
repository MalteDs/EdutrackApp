package com.example.demo.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.Permission;
import com.example.demo.repositories.PermissionRepository;
import com.example.demo.services.interfaces.PermissionService;

public class PermissionServiceImpl implements PermissionService {

	@Autowired
	private PermissionRepository permissionRepo;
	
	@Override
	public List<Permission> showAllPermissions() {
		// TODO Auto-generated method stub
		return permissionRepo.findAll();
	}

	@Override
	public void savePermission(Permission permission) {
		permissionRepo.save(permission);
	}

	@Override
	public void deletePermission(Permission permission) {
		permissionRepo.delete(permission);
	}

}

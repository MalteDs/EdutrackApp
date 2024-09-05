package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Rolepermission;
import com.example.demo.model.RolepermissionId;
import java.util.List;
import com.example.demo.model.Permission;
import com.example.demo.model.Role;

public interface RolepermissionRepository extends JpaRepository<Rolepermission, RolepermissionId> {
	List<Rolepermission> findByPermissionsPermissions(Permission permissionsPermissions);
	List<Rolepermission> findByRoleRole(Role roleRole);
}

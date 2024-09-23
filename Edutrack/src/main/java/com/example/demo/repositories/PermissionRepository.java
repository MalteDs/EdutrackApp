package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Permission;
import java.util.List;


public interface PermissionRepository extends JpaRepository<Permission, Integer> {
	Permission findByName(String name);
	
	@Query(
	        value = "Select p.* from permissions p, rolepermissions rp, userrole ur "+
	                "where p.permissions_id = rp.permissions_id and  rp.role_id = ur.role_id and ur.user_id = ?1",
	        nativeQuery = true)
	List<Permission> findByUser(Integer id);
}

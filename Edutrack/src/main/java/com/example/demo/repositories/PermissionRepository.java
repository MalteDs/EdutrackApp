package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Permission;
import java.util.List;


public interface PermissionRepository extends JpaRepository<Permission, Integer> {
	Permission findByName(String name);
	
	@Query(
	        value = "Select p.* from permission p, user_role ur "+
	                "where p.role_id = ur.role_id and ur.user_id = ?1",
	        nativeQuery = true)
	List<Permission> findByUser(String id);
}

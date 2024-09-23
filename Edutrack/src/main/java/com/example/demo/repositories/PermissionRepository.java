package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Permission;


public interface PermissionRepository extends JpaRepository<Permission, Integer> {
	Permission findByName(String name);
	
	@Query("SELECT p FROM Permission p JOIN p.rolepermissions rp WHERE rp.user.id = ?1")
	List<Permission> findByUser(String id);
}

package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Permission;
import java.util.List;


public interface PermissionRepository extends JpaRepository<Permission, Integer> {
	Permission findByName(String name);
}

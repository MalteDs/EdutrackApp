package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Role;
import java.util.List;


public interface RoleRepository extends JpaRepository<Role, Integer>{
	Role findByName(String name);
}

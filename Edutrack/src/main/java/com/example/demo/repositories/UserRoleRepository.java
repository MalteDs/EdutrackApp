package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Userrole;
import com.example.demo.model.UserroleId;


public interface UserRoleRepository extends JpaRepository<Userrole, UserroleId> {
	
}

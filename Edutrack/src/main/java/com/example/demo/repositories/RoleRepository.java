package com.example.demo.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.demo.model.Role;
import com.example.demo.model.Permission; 
import com.example.demo.model.Rolepermission;

public interface RoleRepository extends JpaRepository<Role, Integer>{
	Role findByName(String name);

	    
	
}

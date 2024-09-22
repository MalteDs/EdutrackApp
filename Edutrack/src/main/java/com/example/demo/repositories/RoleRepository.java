package com.example.demo.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.demo.model.Role;
import com.example.demo.model.Permission; 

public interface RoleRepository extends JpaRepository<Role, Integer>{
	Role findByName(String name);

	@Query("SELECT r FROM Role r JOIN r.rolepermissions rp WHERE rp.permission = :permission")
	List<Role> searchRolebyPermission(Permission permission);
	
}

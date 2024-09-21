package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Userrole;
import com.example.demo.model.UserroleId;
import java.util.List;
import com.example.demo.model.Role;
import com.example.demo.model.User;




public interface UserRoleRepository extends JpaRepository<Userrole, UserroleId> {
	
	List<Userrole> findByRole(Role role);
	List<Userrole> findByUserCourse(User userCourse);
}

package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.User;
import org.springframework.data.util.Streamable;


@Repository
public interface UserRepository extends JpaRepository<User, String> {

	User findByUsername(String name);
	void deleteById(String id);
}

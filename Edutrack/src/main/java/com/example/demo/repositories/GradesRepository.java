package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Grades;

@Repository
public interface GradesRepository extends JpaRepository<Grades, String>{

}

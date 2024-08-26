package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Classes;

@Repository
public interface ClassessRepository extends JpaRepository<Classes, String>{

}

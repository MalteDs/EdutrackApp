package com.example.demo.repositories;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Grade;

@Repository
public interface GradeRepository extends JpaRepository<Grade, String> {
    BigDecimal findGradeByUser_Id(Integer userId);
}
package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "grades")
public class Grade {
    @Id
    @Column(name = "name", nullable = false, length = 4000)
    private String name;

    @Column(name = "final_grade", nullable = false)
    private BigDecimal finalGrade;

    @Column(name = "observations", length = 4000)
    private String observations;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_course_id")
    private User userCourse;

}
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
    @Column(name = "name", nullable = false, length = Integer.MAX_VALUE)
    private String name;

    @Column(name = "final_grade", nullable = false)
    private BigDecimal finalGrade;

    @Column(name = "observations", length = Integer.MAX_VALUE)
    private String observations;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_course_id")
    private User userCourse;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getFinalGrade() {
		return finalGrade;
	}

	public void setFinalGrade(BigDecimal finalGrade) {
		this.finalGrade = finalGrade;
	}

	public String getObservations() {
		return observations;
	}

	public void setObservations(String observations) {
		this.observations = observations;
	}

	public User getUserCourse() {
		return userCourse;
	}

	public void setUserCourse(User userCourse) {
		this.userCourse = userCourse;
	}

}
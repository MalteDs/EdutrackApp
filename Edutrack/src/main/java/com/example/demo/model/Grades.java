package com.example.demo.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "grades")
public class Grades implements Serializable {

	private String name;
	private double final_grade;
	private String observations;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getFinal_grade() {
		return final_grade;
	}
	public void setFinal_grade(double final_grade) {
		this.final_grade = final_grade;
	}
	public String getObservations() {
		return observations;
	}
	public void setObservations(String observations) {
		this.observations = observations;
	}
}

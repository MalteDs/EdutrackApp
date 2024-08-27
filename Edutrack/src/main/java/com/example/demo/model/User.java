package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "\"User\"")
public class User {
    @Id
    @Column(name = "id", nullable = false, length = 4000)
    private String id;

    @Column(name = "name", length = 4000)
    private String name;

    @Column(name = "identification_number", length = 10)
    private String identificationNumber;

    @Column(name = "birthdate")
    private LocalDate birthdate;

    @Column(name = "password", length = 4000)
    private String password;

}
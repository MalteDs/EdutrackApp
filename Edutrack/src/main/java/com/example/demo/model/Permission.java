package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@Getter
@Setter
@Entity
@Table(name = "permissions")
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @ColumnDefault("nextval('permissions_permissions_id_seq'")
    @Column(name = "permissions_id", nullable = false)
    private Integer id;

    @Column(name = "description", length = 4000)
    private String description;

    @Column(name = "name", nullable = false, length = 4000)
    private String name;

}
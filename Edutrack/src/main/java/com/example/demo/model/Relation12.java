package com.example.demo.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "relation_12")
public class Relation12 {
    @EmbeddedId
    private Relation12Id id;

    //TODO [Reverse Engineering] generate columns from DB
}
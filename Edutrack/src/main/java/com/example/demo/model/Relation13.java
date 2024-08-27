package com.example.demo.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "relation_13")
public class Relation13 {
    @EmbeddedId
    private Relation13Id id;

    //TODO [Reverse Engineering] generate columns from DB
}
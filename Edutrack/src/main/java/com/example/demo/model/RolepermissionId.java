package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class RolepermissionId implements Serializable {
    private static final long serialVersionUID = -8361773536897746941L;
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id", nullable = false)
    private Integer roleId;

    @Column(name = "permissions_id", nullable = false)
    private Integer permissionsId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        RolepermissionId entity = (RolepermissionId) o;
        return Objects.equals(this.roleId, entity.roleId) &&
                Objects.equals(this.permissionsId, entity.permissionsId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roleId, permissionsId);
    }

}
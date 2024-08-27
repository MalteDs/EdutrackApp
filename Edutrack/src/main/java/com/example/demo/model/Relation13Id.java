package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class Relation13Id implements Serializable {
    private static final long serialVersionUID = 5511704989701763305L;
    @Column(name = "role_role_id", nullable = false)
    private Integer roleRoleId;

    @Column(name = "permissions_permissions_id", nullable = false)
    private Integer permissionsPermissionsId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Relation13Id entity = (Relation13Id) o;
        return Objects.equals(this.roleRoleId, entity.roleRoleId) &&
                Objects.equals(this.permissionsPermissionsId, entity.permissionsPermissionsId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roleRoleId, permissionsPermissionsId);
    }

}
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
public class Relation12Id implements Serializable {
    private static final long serialVersionUID = 7816342002201674669L;
    @Column(name = "user_course_id", nullable = false, length = 10)
    private String userCourseId;

    @Column(name = "role_role_id", nullable = false)
    private Integer roleRoleId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Relation12Id entity = (Relation12Id) o;
        return Objects.equals(this.userCourseId, entity.userCourseId) &&
                Objects.equals(this.roleRoleId, entity.roleRoleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userCourseId, roleRoleId);
    }

}
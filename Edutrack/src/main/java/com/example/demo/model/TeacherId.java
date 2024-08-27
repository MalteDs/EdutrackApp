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
public class TeacherId implements Serializable {
    private static final long serialVersionUID = 5719248830948343751L;
    @Column(name = "user_course_id", nullable = false, length = 10)
    private String userCourseId;

    @Column(name = "schedule_schedule_id", nullable = false)
    private Integer scheduleScheduleId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TeacherId entity = (TeacherId) o;
        return Objects.equals(this.scheduleScheduleId, entity.scheduleScheduleId) &&
                Objects.equals(this.userCourseId, entity.userCourseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scheduleScheduleId, userCourseId);
    }

}
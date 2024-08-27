package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "teacher")
public class Teacher {
    @EmbeddedId
    private TeacherId id;

    @MapsId("userCourseId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_course_id", nullable = false)
    private User userCourse;

    @MapsId("scheduleScheduleId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "schedule_schedule_id", nullable = false)
    private Schedule scheduleSchedule;

}
package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "schedule")
public class Schedule {
    @Id
    @Column(name = "id", nullable = false, length = Integer.MAX_VALUE)
    private String id;

    @Column(name = "start_time", length = Integer.MAX_VALUE)
    private String startTime;

    @Column(name = "end_time", length = Integer.MAX_VALUE)
    private String endTime;

    @Column(name = "classroom", length = Integer.MAX_VALUE)
    private String classroom;

    @Column(name = "days", length = Integer.MAX_VALUE)
    private String days;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_course_id", nullable = false)
    private User userCourse;

}
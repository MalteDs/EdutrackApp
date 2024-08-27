package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@Getter
@Setter
@Entity
@Table(name = "schedule")
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @ColumnDefault("nextval('schedule_schedule_id_seq'")
    @Column(name = "schedule_id", nullable = false)
    private Integer id;

    @Column(name = "id", nullable = false, length = 4000)
    private String id1;

    @Column(name = "start_time", length = 4000)
    private String startTime;

    @Column(name = "end_time", length = 4000)
    private String endTime;

    @Column(name = "classroom", length = 4000)
    private String classroom;

    @Column(name = "days", length = 4000)
    private String days;

}
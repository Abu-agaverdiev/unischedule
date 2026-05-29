package com.unischedule.unischedule.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "groups")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String faculty;

    @Column(name = "group_year")
    private Integer year;

    // Связь: одна группа имеет много студентов
    @OneToMany(mappedBy = "group")
    private List<User> students = new ArrayList<>();

    // Связь: одна группа имеет много занятий в расписании
    @OneToMany(mappedBy = "group")
    private List<ScheduleItem> scheduleItems = new ArrayList<>();
}
package com.unischedule.unischedule.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "substitutions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Substitution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Связь: преподаватель, которого заменяют
    @ManyToOne
    @JoinColumn(name = "original_teacher_id", nullable = false)
    private User originalTeacher;

    // Связь: преподаватель, который заменяет
    @ManyToOne
    @JoinColumn(name = "substitute_teacher_id", nullable = false)
    private User substituteTeacher;

    // Связь: занятие, которое заменяется
    @ManyToOne
    @JoinColumn(name = "schedule_item_id", nullable = false)
    private ScheduleItem scheduleItem;

    @Column(nullable = false)
    private LocalDate substitutionDate;

    private String reason;
}
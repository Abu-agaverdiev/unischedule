package com.unischedule.unischedule.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "substitutions")
public class Substitution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "original_teacher_id", nullable = false)
    private User originalTeacher;

    @ManyToOne
    @JoinColumn(name = "substitute_teacher_id", nullable = false)
    private User substituteTeacher;

    @ManyToOne
    @JoinColumn(name = "schedule_item_id", nullable = false)
    private ScheduleItem scheduleItem;

    @Column(nullable = false)
    private LocalDate substitutionDate;

    private String reason;

    // Конструктор по умолчанию
    public Substitution() {}

    // Конструктор с параметрами
    public Substitution(User originalTeacher, User substituteTeacher, ScheduleItem scheduleItem, LocalDate substitutionDate, String reason) {
        this.originalTeacher = originalTeacher;
        this.substituteTeacher = substituteTeacher;
        this.scheduleItem = scheduleItem;
        this.substitutionDate = substitutionDate;
        this.reason = reason;
    }

    // Геттеры
    public Long getId() { return id; }
    public User getOriginalTeacher() { return originalTeacher; }
    public User getSubstituteTeacher() { return substituteTeacher; }
    public ScheduleItem getScheduleItem() { return scheduleItem; }
    public LocalDate getSubstitutionDate() { return substitutionDate; }
    public String getReason() { return reason; }

    // Сеттеры
    public void setId(Long id) { this.id = id; }
    public void setOriginalTeacher(User originalTeacher) { this.originalTeacher = originalTeacher; }
    public void setSubstituteTeacher(User substituteTeacher) { this.substituteTeacher = substituteTeacher; }
    public void setScheduleItem(ScheduleItem scheduleItem) { this.scheduleItem = scheduleItem; }
    public void setSubstitutionDate(LocalDate substitutionDate) { this.substitutionDate = substitutionDate; }
    public void setReason(String reason) { this.reason = reason; }
}
package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class SubstitutionTest {

    @Test
    void testNoArgsConstructor() {
        Substitution sub = new Substitution();
        assertNotNull(sub);
        assertNull(sub.getId());
        assertNull(sub.getOriginalTeacher());
        assertNull(sub.getSubstituteTeacher());
        assertNull(sub.getScheduleItem());
        assertNull(sub.getSubstitutionDate());
        assertNull(sub.getReason());
    }

    @Test
    void testConstructorWithParams() {
        User originalTeacher = new User();
        originalTeacher.setId(1L);
        User substituteTeacher = new User();
        substituteTeacher.setId(2L);
        ScheduleItem scheduleItem = new ScheduleItem();
        scheduleItem.setId(1L);
        LocalDate date = LocalDate.of(2026, 5, 15);

        Substitution sub = new Substitution(originalTeacher, substituteTeacher, scheduleItem, date, "Болезнь");

        assertEquals(originalTeacher, sub.getOriginalTeacher());
        assertEquals(substituteTeacher, sub.getSubstituteTeacher());
        assertEquals(scheduleItem, sub.getScheduleItem());
        assertEquals(date, sub.getSubstitutionDate());
        assertEquals("Болезнь", sub.getReason());
    }

    @Test
    void testSettersAndGetters() {
        Substitution sub = new Substitution();
        User originalTeacher = new User();
        User substituteTeacher = new User();
        ScheduleItem scheduleItem = new ScheduleItem();
        LocalDate date = LocalDate.now();

        sub.setId(1L);
        sub.setOriginalTeacher(originalTeacher);
        sub.setSubstituteTeacher(substituteTeacher);
        sub.setScheduleItem(scheduleItem);
        sub.setSubstitutionDate(date);
        sub.setReason("Отпуск");

        assertEquals(1L, sub.getId());
        assertEquals(originalTeacher, sub.getOriginalTeacher());
        assertEquals(substituteTeacher, sub.getSubstituteTeacher());
        assertEquals(scheduleItem, sub.getScheduleItem());
        assertEquals(date, sub.getSubstitutionDate());
        assertEquals("Отпуск", sub.getReason());
    }
}
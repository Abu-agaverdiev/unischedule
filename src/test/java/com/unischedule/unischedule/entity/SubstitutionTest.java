package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class SubstitutionTest {

    @Test
    void testNoArgsConstructor() {
        Substitution sub = new Substitution();
        assertNotNull(sub);
    }

    @Test
    void testSettersAndGetters() {
        Substitution sub = new Substitution();
        User originalTeacher = new User();
        originalTeacher.setId(1L);
        User substituteTeacher = new User();
        substituteTeacher.setId(2L);
        ScheduleItem scheduleItem = new ScheduleItem();
        scheduleItem.setId(3L);
        LocalDate date = LocalDate.now();

        sub.setId(1L);
        sub.setOriginalTeacher(originalTeacher);
        sub.setSubstituteTeacher(substituteTeacher);
        sub.setScheduleItem(scheduleItem);
        sub.setSubstitutionDate(date);
        sub.setReason("Болезнь");

        assertEquals(1L, sub.getId());
        assertEquals(1L, sub.getOriginalTeacher().getId());
        assertEquals(2L, sub.getSubstituteTeacher().getId());
        assertEquals(3L, sub.getScheduleItem().getId());
        assertEquals(date, sub.getSubstitutionDate());
        assertEquals("Болезнь", sub.getReason());
    }

    @Test
    void testAllRelations() {
        Substitution sub = new Substitution();
        User teacher1 = new User();
        User teacher2 = new User();
        ScheduleItem item = new ScheduleItem();

        sub.setOriginalTeacher(teacher1);
        sub.setSubstituteTeacher(teacher2);
        sub.setScheduleItem(item);

        assertNotNull(sub.getOriginalTeacher());
        assertNotNull(sub.getSubstituteTeacher());
        assertNotNull(sub.getScheduleItem());
    }
}
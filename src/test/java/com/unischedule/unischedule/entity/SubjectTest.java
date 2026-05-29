package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SubjectTest {

    @Test
    void testNoArgsConstructor() {
        Subject subject = new Subject();
        assertNotNull(subject);
    }

    @Test
    void testSettersAndGetters() {
        Subject subject = new Subject();
        subject.setId(1L);
        subject.setName("Java");
        subject.setDescription("Программирование");
        subject.setCredits(5);

        assertEquals(1L, subject.getId());
        assertEquals("Java", subject.getName());
        assertEquals("Программирование", subject.getDescription());
        assertEquals(5, subject.getCredits());
    }

    @Test
    void testTeacherRelation() {
        Subject subject = new Subject();
        User teacher = new User();
        teacher.setId(1L);
        subject.setTeacher(teacher);

        assertNotNull(subject.getTeacher());
        assertEquals(1L, subject.getTeacher().getId());
    }
}
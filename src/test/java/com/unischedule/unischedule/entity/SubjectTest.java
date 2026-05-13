package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SubjectTest {

    @Test
    void testNoArgsConstructor() {
        Subject subject = new Subject();
        assertNotNull(subject);
        assertNull(subject.getId());
        assertNull(subject.getName());
        assertNull(subject.getDescription());
        assertNull(subject.getTeacher());
        assertNull(subject.getCredits());
    }

    @Test
    void testAllArgsConstructor() {
        Subject subject = new Subject(1L, "Java", "Программирование", null, 5);
        assertEquals(1L, subject.getId());
        assertEquals("Java", subject.getName());
        assertEquals("Программирование", subject.getDescription());
        assertEquals(5, subject.getCredits());
    }

    @Test
    void testSettersAndGetters() {
        Subject subject = new Subject();
        subject.setId(1L);
        subject.setName("Java");
        subject.setDescription("Обучение Java");
        subject.setCredits(5);

        assertEquals(1L, subject.getId());
        assertEquals("Java", subject.getName());
        assertEquals("Обучение Java", subject.getDescription());
        assertEquals(5, subject.getCredits());
    }
}
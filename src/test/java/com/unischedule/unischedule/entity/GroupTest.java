package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GroupTest {

    @Test
    void testNoArgsConstructor() {
        Group group = new Group();
        assertNotNull(group);
    }

    @Test
    void testAllArgsConstructor() {
        Group group = new Group(1L, "ИВТ-31", "ФИТ", 2026);
        assertEquals(1L, group.getId());
        assertEquals("ИВТ-31", group.getName());
        assertEquals("ФИТ", group.getFaculty());
        assertEquals(2026, group.getYear());
    }

    @Test
    void testSettersAndGetters() {
        Group group = new Group();
        group.setId(2L);
        group.setName("ИВТ-32");
        group.setFaculty("ФИТ");
        group.setYear(2025);

        assertEquals(2L, group.getId());
        assertEquals("ИВТ-32", group.getName());
        assertEquals("ФИТ", group.getFaculty());
        assertEquals(2025, group.getYear());
    }
}
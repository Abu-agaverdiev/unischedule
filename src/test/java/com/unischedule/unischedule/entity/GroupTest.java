package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GroupTest {

    @Test
    void testNoArgsConstructor() {
        Group group = new Group();
        assertNotNull(group);
        assertNull(group.getId());
        assertNull(group.getName());
    }

    @Test
    void testSettersAndGetters() {
        Group group = new Group();
        group.setId(1L);
        group.setName("ИВТ-31");
        group.setFaculty("ФИТ");
        group.setYear(2026);

        assertEquals(1L, group.getId());
        assertEquals("ИВТ-31", group.getName());
        assertEquals("ФИТ", group.getFaculty());
        assertEquals(2026, group.getYear());
    }

    @Test
    void testStudentsListNotNull() {
        Group group = new Group();
        assertNotNull(group.getStudents());
    }

    @Test
    void testScheduleItemsListNotNull() {
        Group group = new Group();
        assertNotNull(group.getScheduleItems());
    }
}
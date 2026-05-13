package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.*;

class ScheduleItemTest {

    @Test
    void testNoArgsConstructor() {
        ScheduleItem item = new ScheduleItem();
        assertNotNull(item);
        assertNull(item.getId());
        assertNull(item.getGroup());
        assertNull(item.getSubject());
        assertNull(item.getTeacher());
        assertNull(item.getAudience());
        assertNull(item.getStartTime());
        assertNull(item.getEndTime());
    }

    @Test
    void testAllArgsConstructor() {
        Group group = new Group(1L, "ИВТ-31", "ФИТ", 2026);
        Subject subject = new Subject(1L, "Java", null, null, 5);
        User teacher = new User();
        Audience audience = new Audience(1L, "101", 30, "Главный");

        ScheduleItem item = new ScheduleItem(1L, group, subject, teacher, audience,
                LocalTime.of(10, 0), LocalTime.of(12, 0), "Лекция", "Понедельник", "101");

        assertEquals(1L, item.getId());
        assertEquals(group, item.getGroup());
        assertEquals(subject, item.getSubject());
        assertEquals(teacher, item.getTeacher());
        assertEquals(audience, item.getAudience());
        assertEquals(LocalTime.of(10, 0), item.getStartTime());
        assertEquals(LocalTime.of(12, 0), item.getEndTime());
        assertEquals("Лекция", item.getType());
        assertEquals("Понедельник", item.getDayOfWeek());
    }

    @Test
    void testSettersAndGetters() {
        ScheduleItem item = new ScheduleItem();
        Group group = new Group();
        Subject subject = new Subject();
        User teacher = new User();
        Audience audience = new Audience();

        item.setId(1L);
        item.setGroup(group);
        item.setSubject(subject);
        item.setTeacher(teacher);
        item.setAudience(audience);
        item.setStartTime(LocalTime.of(9, 0));
        item.setEndTime(LocalTime.of(11, 0));
        item.setType("Практика");
        item.setDayOfWeek("Вторник");

        assertEquals(1L, item.getId());
        assertEquals(group, item.getGroup());
        assertEquals(subject, item.getSubject());
        assertEquals(teacher, item.getTeacher());
        assertEquals(audience, item.getAudience());
        assertEquals(LocalTime.of(9, 0), item.getStartTime());
        assertEquals(LocalTime.of(11, 0), item.getEndTime());
        assertEquals("Практика", item.getType());
        assertEquals("Вторник", item.getDayOfWeek());
    }
}
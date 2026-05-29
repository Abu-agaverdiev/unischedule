package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.*;

class ScheduleItemTest {

    @Test
    void testNoArgsConstructor() {
        ScheduleItem item = new ScheduleItem();
        assertNotNull(item);
    }

    @Test
    void testSettersAndGetters() {
        ScheduleItem item = new ScheduleItem();
        item.setId(1L);
        item.setStartTime(LocalTime.of(10, 0));
        item.setEndTime(LocalTime.of(12, 0));
        item.setType("Лекция");
        item.setDayOfWeek("Понедельник");
        item.setRoom("101");

        assertEquals(1L, item.getId());
        assertEquals(LocalTime.of(10, 0), item.getStartTime());
        assertEquals(LocalTime.of(12, 0), item.getEndTime());
        assertEquals("Лекция", item.getType());
        assertEquals("Понедельник", item.getDayOfWeek());
        assertEquals("101", item.getRoom());
    }

    @Test
    void testGroupRelation() {
        ScheduleItem item = new ScheduleItem();
        Group group = new Group();
        group.setId(1L);
        group.setName("ИВТ-31");
        item.setGroup(group);

        assertNotNull(item.getGroup());
        assertEquals(1L, item.getGroup().getId());
        assertEquals("ИВТ-31", item.getGroup().getName());
    }

    @Test
    void testSubjectRelation() {
        ScheduleItem item = new ScheduleItem();
        Subject subject = new Subject();
        subject.setId(1L);
        subject.setName("Java");
        item.setSubject(subject);

        assertNotNull(item.getSubject());
        assertEquals(1L, item.getSubject().getId());
        assertEquals("Java", item.getSubject().getName());
    }

    @Test
    void testTeacherRelation() {
        ScheduleItem item = new ScheduleItem();
        User teacher = new User();
        teacher.setId(1L);
        teacher.setUsername("ivanov");
        item.setTeacher(teacher);

        assertNotNull(item.getTeacher());
        assertEquals(1L, item.getTeacher().getId());
        assertEquals("ivanov", item.getTeacher().getUsername());
    }

    @Test
    void testAudienceRelation() {
        ScheduleItem item = new ScheduleItem();
        Audience audience = new Audience();
        audience.setId(1L);
        audience.setNumber("101");
        item.setAudience(audience);

        assertNotNull(item.getAudience());
        assertEquals(1L, item.getAudience().getId());
        assertEquals("101", item.getAudience().getNumber());
    }
}
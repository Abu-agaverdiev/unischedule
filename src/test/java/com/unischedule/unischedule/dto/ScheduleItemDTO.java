package com.unischedule.unischedule.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.*;

class ScheduleItemDTOTest {

    @Test
    void testNoArgsConstructor() {
        ScheduleItemDTO dto = new ScheduleItemDTO();
        assertNotNull(dto);
    }

    @Test
    void testSettersAndGetters() {
        ScheduleItemDTO dto = new ScheduleItemDTO();
        dto.setId(1L);
        dto.setGroupId(10L);
        dto.setSubjectId(20L);
        dto.setTeacherId(30L);
        dto.setAudienceId(40L);
        dto.setDayOfWeek("Понедельник");
        dto.setStartTime(LocalTime.of(10, 0));
        dto.setEndTime(LocalTime.of(12, 0));
        dto.setType("Лекция");
        dto.setRoom("101");

        assertEquals(1L, dto.getId());
        assertEquals(10L, dto.getGroupId());
        assertEquals(20L, dto.getSubjectId());
        assertEquals(30L, dto.getTeacherId());
        assertEquals(40L, dto.getAudienceId());
        assertEquals("Понедельник", dto.getDayOfWeek());
        assertEquals(LocalTime.of(10, 0), dto.getStartTime());
        assertEquals(LocalTime.of(12, 0), dto.getEndTime());
        assertEquals("Лекция", dto.getType());
        assertEquals("101", dto.getRoom());
    }
}
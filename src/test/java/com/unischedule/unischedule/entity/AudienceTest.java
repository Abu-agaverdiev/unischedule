package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AudienceTest {

    @Test
    void testNoArgsConstructor() {
        Audience audience = new Audience();
        assertNotNull(audience);
    }

    @Test
    void testSettersAndGetters() {
        Audience audience = new Audience();
        audience.setId(1L);
        audience.setNumber("101");
        audience.setCapacity(30);
        audience.setBuilding("Главный");

        assertEquals(1L, audience.getId());
        assertEquals("101", audience.getNumber());
        assertEquals(30, audience.getCapacity());
        assertEquals("Главный", audience.getBuilding());
    }

    @Test
    void testScheduleItemsListNotNull() {
        Audience audience = new Audience();
        assertNotNull(audience.getScheduleItems());
    }
}
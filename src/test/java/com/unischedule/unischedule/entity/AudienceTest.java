package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AudienceTest {

    @Test
    void testNoArgsConstructor() {
        Audience audience = new Audience();
        assertNotNull(audience);
        assertNull(audience.getId());
        assertNull(audience.getNumber());
        assertNull(audience.getCapacity());
        assertNull(audience.getBuilding());
    }

    @Test
    void testAllArgsConstructor() {
        Audience audience = new Audience(1L, "101", 30, "Главный корпус");
        assertEquals(1L, audience.getId());
        assertEquals("101", audience.getNumber());
        assertEquals(30, audience.getCapacity());
        assertEquals("Главный корпус", audience.getBuilding());
    }

    @Test
    void testSettersAndGetters() {
        Audience audience = new Audience();
        audience.setId(1L);
        audience.setNumber("202");
        audience.setCapacity(50);
        audience.setBuilding("Корпус Б");

        assertEquals(1L, audience.getId());
        assertEquals("202", audience.getNumber());
        assertEquals(50, audience.getCapacity());
        assertEquals("Корпус Б", audience.getBuilding());
    }
}
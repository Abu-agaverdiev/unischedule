package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void testNoArgsConstructor() {
        Role role = new Role();
        assertNotNull(role);
        assertNull(role.getId());
        assertNull(role.getName());
        assertNull(role.getDescription());
    }

    @Test
    void testAllArgsConstructor() {
        Role role = new Role(1L, "ADMIN", "Полный доступ");
        assertEquals(1L, role.getId());
        assertEquals("ADMIN", role.getName());
        assertEquals("Полный доступ", role.getDescription());
    }

    @Test
    void testSettersAndGetters() {
        Role role = new Role();
        role.setId(1L);
        role.setName("USER");
        role.setDescription("Обычный пользователь");

        assertEquals(1L, role.getId());
        assertEquals("USER", role.getName());
        assertEquals("Обычный пользователь", role.getDescription());
    }
}
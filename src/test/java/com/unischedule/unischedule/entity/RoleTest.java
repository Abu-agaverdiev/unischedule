package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void testNoArgsConstructor() {
        Role role = new Role();
        assertNotNull(role);
    }

    @Test
    void testSettersAndGetters() {
        Role role = new Role();
        role.setId(1L);
        role.setName("ADMIN");
        role.setDescription("Администратор");

        assertEquals(1L, role.getId());
        assertEquals("ADMIN", role.getName());
        assertEquals("Администратор", role.getDescription());
    }

    @Test
    void testUsersListNotNull() {
        Role role = new Role();
        assertNotNull(role.getUsers());
    }
}
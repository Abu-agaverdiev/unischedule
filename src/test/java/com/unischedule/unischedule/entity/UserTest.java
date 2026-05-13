package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testNoArgsConstructor() {
        User user = new User();
        assertNotNull(user);
        assertNull(user.getId());
        assertNull(user.getUsername());
        assertNull(user.getPassword());
        assertNull(user.getEmail());
    }

    @Test
    void testSettersAndGetters() {
        User user = new User();
        user.setId(1L);
        user.setUsername("admin");
        user.setPassword("admin123");
        user.setEmail("admin@mail.ru");
        user.setFirstName("Admin");
        user.setLastName("Adminov");

        assertEquals(1L, user.getId());
        assertEquals("admin", user.getUsername());
        assertEquals("admin123", user.getPassword());
        assertEquals("admin@mail.ru", user.getEmail());
        assertEquals("Admin", user.getFirstName());
        assertEquals("Adminov", user.getLastName());
    }
}
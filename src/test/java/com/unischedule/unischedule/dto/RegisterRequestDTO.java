package com.unischedule.unischedule.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegisterRequestTest {

    @Test
    void testNoArgsConstructor() {
        RegisterRequest request = new RegisterRequest();
        assertNotNull(request);
    }

    @Test
    void testAllArgsConstructor() {
        RegisterRequest request = new RegisterRequest("student", "pass123", "student@mail.ru", "Иван", "Иванов", "STUDENT");
        assertEquals("student", request.getUsername());
        assertEquals("pass123", request.getPassword());
        assertEquals("student@mail.ru", request.getEmail());
        assertEquals("Иван", request.getFirstName());
        assertEquals("Иванов", request.getLastName());
        assertEquals("STUDENT", request.getRole());
    }

    @Test
    void testSettersAndGetters() {
        RegisterRequest request = new RegisterRequest();
        request.setUsername("newuser");
        request.setPassword("newpass");
        request.setEmail("new@mail.ru");
        request.setFirstName("Петр");
        request.setLastName("Петров");
        request.setRole("ADMIN");

        assertEquals("newuser", request.getUsername());
        assertEquals("newpass", request.getPassword());
        assertEquals("new@mail.ru", request.getEmail());
        assertEquals("Петр", request.getFirstName());
        assertEquals("Петров", request.getLastName());
        assertEquals("ADMIN", request.getRole());
    }
}
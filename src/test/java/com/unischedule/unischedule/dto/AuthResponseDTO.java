package com.unischedule.unischedule.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthResponseTest {

    @Test
    void testNoArgsConstructor() {
        AuthResponse response = new AuthResponse();
        assertNotNull(response);
    }

    @Test
    void testAllArgsConstructor() {
        AuthResponse response = new AuthResponse("token123", "admin", "ADMIN");
        assertEquals("token123", response.getToken());
        assertEquals("admin", response.getUsername());
        assertEquals("ADMIN", response.getRole());
    }

    @Test
    void testSettersAndGetters() {
        AuthResponse response = new AuthResponse();
        response.setToken("newToken");
        response.setUsername("user");
        response.setRole("USER");

        assertEquals("newToken", response.getToken());
        assertEquals("user", response.getUsername());
        assertEquals("USER", response.getRole());
    }
}
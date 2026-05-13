package com.unischedule.unischedule.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ErrorResponseTest {

    @Test
    void testNoArgsConstructor() {
        ErrorResponse response = new ErrorResponse();
        assertNotNull(response);
    }

    @Test
    void testAllArgsConstructor() {
        ErrorResponse response = new ErrorResponse("Ошибка", 404, System.currentTimeMillis());
        assertEquals("Ошибка", response.getMessage());
        assertEquals(404, response.getStatus());
    }

    @Test
    void testSettersAndGetters() {
        ErrorResponse response = new ErrorResponse();
        long now = System.currentTimeMillis();
        response.setMessage("Тестовая ошибка");
        response.setStatus(500);
        response.setTimestamp(now);

        assertEquals("Тестовая ошибка", response.getMessage());
        assertEquals(500, response.getStatus());
        assertEquals(now, response.getTimestamp());
    }
}
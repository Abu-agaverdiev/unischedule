package com.unischedule.unischedule.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class WebControllerTest {

    @Autowired
    private WebController webController;

    @Test
    void testControllerIsNotNull() {
        assertNotNull(webController);
    }

    @Test
    void testHomePage() {
        String result = webController.home();
        assertEquals("dashboard", result);
    }

    @Test
    void testDashboardPage() {
        String result = webController.dashboard();
        assertEquals("dashboard", result);
    }
}
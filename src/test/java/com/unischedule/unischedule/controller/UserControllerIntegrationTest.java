package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.User;
import com.unischedule.unischedule.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class UserControllerIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    void testSaveAndFindUser() {
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("password123");  // ← ОБЯЗАТЕЛЬНО!
        user.setEmail("test@mail.ru");

        User saved = userRepository.save(user);

        assertNotNull(saved.getId());
        assertEquals("testuser", saved.getUsername());
        assertEquals("password123", saved.getPassword());
    }

    @Test
    void testFindAllUsers() {
        User u1 = new User();
        u1.setUsername("user1");
        u1.setPassword("pass1");  // ← ОБЯЗАТЕЛЬНО!
        u1.setEmail("user1@mail.ru");

        User u2 = new User();
        u2.setUsername("user2");
        u2.setPassword("pass2");  // ← ОБЯЗАТЕЛЬНО!
        u2.setEmail("user2@mail.ru");

        userRepository.save(u1);
        userRepository.save(u2);

        var users = userRepository.findAll();

        assertEquals(2, users.size());
    }

    @Test
    void testDeleteUser() {
        User user = new User();
        user.setUsername("deleteuser");
        user.setPassword("pass123");  // ← ОБЯЗАТЕЛЬНО!
        user.setEmail("delete@mail.ru");

        User saved = userRepository.save(user);

        userRepository.deleteById(saved.getId());

        var found = userRepository.findById(saved.getId()).orElse(null);
        assertNull(found);
    }
}
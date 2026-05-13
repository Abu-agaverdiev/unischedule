package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.Group;
import com.unischedule.unischedule.repository.GroupRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class GroupControllerIntegrationTest {

    @Autowired
    private GroupRepository groupRepository;

    @BeforeEach
    void setUp() {
        groupRepository.deleteAll();
    }

    @Test
    void testSaveGroup() {
        Group group = new Group();
        group.setName("ИВТ-31");
        group.setFaculty("ФИТ");
        group.setYear(2026);

        Group saved = groupRepository.save(group);

        assertNotNull(saved.getId());
        assertEquals("ИВТ-31", saved.getName());
    }

    @Test
    void testFindAllGroups() {
        Group group1 = new Group();
        group1.setName("ИВТ-31");
        Group group2 = new Group();
        group2.setName("ИВТ-32");

        groupRepository.save(group1);
        groupRepository.save(group2);

        var groups = groupRepository.findAll();

        assertEquals(2, groups.size());
    }

    @Test
    void testDeleteGroup() {
        Group group = new Group();
        group.setName("ИВТ-31");
        Group saved = groupRepository.save(group);

        groupRepository.deleteById(saved.getId());

        var found = groupRepository.findById(saved.getId()).orElse(null);
        assertNull(found);
    }

    @Test
    void testFindGroupById() {
        Group group = new Group();
        group.setName("ИВТ-31");
        Group saved = groupRepository.save(group);

        var found = groupRepository.findById(saved.getId()).orElse(null);

        assertNotNull(found);
        assertEquals("ИВТ-31", found.getName());
    }
}
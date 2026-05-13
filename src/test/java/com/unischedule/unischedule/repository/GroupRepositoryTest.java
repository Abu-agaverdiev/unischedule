package com.unischedule.unischedule.repository;

import com.unischedule.unischedule.entity.Group;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class GroupRepositoryTest {

    @Autowired
    private GroupRepository groupRepository;

    @Test
    void testSaveAndFind() {
        String uniqueName = "TEST_GROUP_" + System.currentTimeMillis();

        Group group = new Group();
        group.setName(uniqueName);
        group.setFaculty("Тестовый факультет");
        group.setYear(2026);

        Group saved = groupRepository.save(group);

        assertNotNull(saved.getId());
        assertEquals(uniqueName, saved.getName());
        assertEquals(2026, saved.getYear());
    }
}
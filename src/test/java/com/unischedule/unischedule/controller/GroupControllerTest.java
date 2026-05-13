package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.Group;
import com.unischedule.unischedule.repository.GroupRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GroupControllerTest {

    @Mock
    private GroupRepository groupRepository;

    @InjectMocks
    private GroupController groupController;

    @Test
    void testGetAllGroups() {
        Group group1 = new Group(1L, "ИВТ-31", "ФИТ", 2026);
        Group group2 = new Group(2L, "ИВТ-32", "ФИТ", 2025);
        List<Group> groups = Arrays.asList(group1, group2);

        when(groupRepository.findAll()).thenReturn(groups);

        List<Group> result = groupController.getAll();

        assertEquals(2, result.size());
        assertEquals("ИВТ-31", result.get(0).getName());
        verify(groupRepository, times(1)).findAll();
    }

    @Test
    void testGetAllGroups_Empty() {
        when(groupRepository.findAll()).thenReturn(Arrays.asList());

        List<Group> result = groupController.getAll();

        assertEquals(0, result.size());
        verify(groupRepository, times(1)).findAll();
    }

    @Test
    void testCreateGroup() {
        Group newGroup = new Group(null, "ПИ-41", "ФИТ", 2026);
        Group savedGroup = new Group(3L, "ПИ-41", "ФИТ", 2026);

        when(groupRepository.save(any(Group.class))).thenReturn(savedGroup);

        Group result = groupController.create(newGroup);

        assertNotNull(result.getId());
        assertEquals("ПИ-41", result.getName());
        verify(groupRepository, times(1)).save(any(Group.class));
    }

    @Test
    void testDeleteGroup() {
        Long groupId = 1L;
        doNothing().when(groupRepository).deleteById(groupId);

        groupController.delete(groupId);

        verify(groupRepository, times(1)).deleteById(groupId);
    }
}
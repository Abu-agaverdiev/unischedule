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
        Group group1 = new Group();
        group1.setId(1L);
        group1.setName("ИВТ-31");

        Group group2 = new Group();
        group2.setId(2L);
        group2.setName("ИВТ-32");

        List<Group> groups = Arrays.asList(group1, group2);
        when(groupRepository.findAll()).thenReturn(groups);

        List<Group> result = groupController.getAll();

        assertEquals(2, result.size());
        assertEquals("ИВТ-31", result.get(0).getName());
        verify(groupRepository, times(1)).findAll();
    }

    @Test
    void testCreateGroup() {
        Group newGroup = new Group();
        newGroup.setName("ПИ-41");

        Group savedGroup = new Group();
        savedGroup.setId(3L);
        savedGroup.setName("ПИ-41");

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
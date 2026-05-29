package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.ScheduleItem;
import com.unischedule.unischedule.repository.ScheduleItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ScheduleControllerTest {

    @Mock
    private ScheduleItemRepository scheduleRepository;

    @InjectMocks
    private ScheduleController scheduleController;

    @Test
    void testGetAllSchedule() {
        ScheduleItem item1 = new ScheduleItem();
        item1.setId(1L);

        ScheduleItem item2 = new ScheduleItem();
        item2.setId(2L);

        List<ScheduleItem> items = Arrays.asList(item1, item2);
        when(scheduleRepository.findAll()).thenReturn(items);

        List<ScheduleItem> result = scheduleController.getAll();

        assertEquals(2, result.size());
        verify(scheduleRepository, times(1)).findAll();
    }

    @Test
    void testGetAllSchedule_Empty() {
        when(scheduleRepository.findAll()).thenReturn(Arrays.asList());

        List<ScheduleItem> result = scheduleController.getAll();

        assertEquals(0, result.size());
        verify(scheduleRepository, times(1)).findAll();
    }

    @Test
    void testCreateScheduleItem() {
        ScheduleItem newItem = new ScheduleItem();
        newItem.setStartTime(LocalTime.of(10, 0));
        newItem.setEndTime(LocalTime.of(12, 0));

        ScheduleItem savedItem = new ScheduleItem();
        savedItem.setId(1L);

        when(scheduleRepository.save(any(ScheduleItem.class))).thenReturn(savedItem);

        ScheduleItem result = scheduleController.create(newItem);

        assertNotNull(result);
        verify(scheduleRepository, times(1)).save(any(ScheduleItem.class));
    }

    @Test
    void testDeleteScheduleItem() {
        Long itemId = 1L;
        doNothing().when(scheduleRepository).deleteById(itemId);

        scheduleController.delete(itemId);

        verify(scheduleRepository, times(1)).deleteById(itemId);
    }
}
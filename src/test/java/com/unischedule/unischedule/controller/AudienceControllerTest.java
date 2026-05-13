package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.Audience;
import com.unischedule.unischedule.repository.AudienceRepository;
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
class AudienceControllerTest {

    @Mock
    private AudienceRepository audienceRepository;

    @InjectMocks
    private AudienceController audienceController;

    @Test
    void testGetAllAudiences() {
        Audience a1 = new Audience(1L, "101", 30, "Главный");
        Audience a2 = new Audience(2L, "102", 40, "Главный");
        List<Audience> audiences = Arrays.asList(a1, a2);

        when(audienceRepository.findAll()).thenReturn(audiences);

        List<Audience> result = audienceController.getAll();

        assertEquals(2, result.size());
        verify(audienceRepository, times(1)).findAll();
    }

    @Test
    void testGetAllAudiences_Empty() {
        when(audienceRepository.findAll()).thenReturn(Arrays.asList());

        List<Audience> result = audienceController.getAll();

        assertEquals(0, result.size());
        verify(audienceRepository, times(1)).findAll();
    }

    @Test
    void testCreateAudience() {
        Audience newAudience = new Audience(null, "101", 30, "Главный");
        Audience savedAudience = new Audience(1L, "101", 30, "Главный");

        when(audienceRepository.save(any(Audience.class))).thenReturn(savedAudience);

        Audience result = audienceController.create(newAudience);

        assertNotNull(result.getId());
        assertEquals("101", result.getNumber());
        verify(audienceRepository, times(1)).save(any(Audience.class));
    }

    @Test
    void testDeleteAudience() {
        Long audienceId = 1L;
        doNothing().when(audienceRepository).deleteById(audienceId);

        audienceController.delete(audienceId);

        verify(audienceRepository, times(1)).deleteById(audienceId);
    }
}
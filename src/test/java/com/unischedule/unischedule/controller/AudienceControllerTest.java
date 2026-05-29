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
        Audience a1 = new Audience();
        a1.setId(1L);
        a1.setNumber("101");
        a1.setCapacity(30);
        a1.setBuilding("Главный");

        Audience a2 = new Audience();
        a2.setId(2L);
        a2.setNumber("102");
        a2.setCapacity(40);
        a2.setBuilding("Главный");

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
        Audience newAudience = new Audience();
        newAudience.setNumber("101");
        newAudience.setCapacity(30);
        newAudience.setBuilding("Главный");

        Audience savedAudience = new Audience();
        savedAudience.setId(1L);
        savedAudience.setNumber("101");
        savedAudience.setCapacity(30);
        savedAudience.setBuilding("Главный");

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
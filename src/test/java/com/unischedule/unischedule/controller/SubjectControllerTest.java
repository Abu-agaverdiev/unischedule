package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.Subject;
import com.unischedule.unischedule.repository.SubjectRepository;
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
class SubjectControllerTest {

    @Mock
    private SubjectRepository subjectRepository;

    @InjectMocks
    private SubjectController subjectController;

    @Test
    void testGetAllSubjects() {
        Subject s1 = new Subject();
        s1.setId(1L);
        s1.setName("Java");

        Subject s2 = new Subject();
        s2.setId(2L);
        s2.setName("Python");

        List<Subject> subjects = Arrays.asList(s1, s2);
        when(subjectRepository.findAll()).thenReturn(subjects);

        List<Subject> result = subjectController.getAll();

        assertEquals(2, result.size());
        verify(subjectRepository, times(1)).findAll();
    }

    @Test
    void testGetAllSubjects_Empty() {
        when(subjectRepository.findAll()).thenReturn(Arrays.asList());

        List<Subject> result = subjectController.getAll();

        assertEquals(0, result.size());
        verify(subjectRepository, times(1)).findAll();
    }

    @Test
    void testCreateSubject() {
        Subject newSubject = new Subject();
        newSubject.setName("Java");

        Subject savedSubject = new Subject();
        savedSubject.setId(1L);
        savedSubject.setName("Java");

        when(subjectRepository.save(any(Subject.class))).thenReturn(savedSubject);

        Subject result = subjectController.create(newSubject);

        assertNotNull(result.getId());
        assertEquals("Java", result.getName());
        verify(subjectRepository, times(1)).save(any(Subject.class));
    }

    @Test
    void testDeleteSubject() {
        Long subjectId = 1L;
        doNothing().when(subjectRepository).deleteById(subjectId);

        subjectController.delete(subjectId);

        verify(subjectRepository, times(1)).deleteById(subjectId);
    }
}
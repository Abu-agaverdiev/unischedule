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
        Subject s1 = new Subject(1L, "Java", null, null, 5);
        Subject s2 = new Subject(2L, "Python", null, null, 4);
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
        Subject newSubject = new Subject(null, "Java", null, null, 5);
        Subject savedSubject = new Subject(1L, "Java", null, null, 5);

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
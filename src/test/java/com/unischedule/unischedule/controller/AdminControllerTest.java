package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.*;
import com.unischedule.unischedule.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminControllerTest {

    @Mock
    private GroupRepository groupRepository;
    @Mock
    private SubjectRepository subjectRepository;
    @Mock
    private AudienceRepository audienceRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private RoleRepository roleRepository;
    @Mock
    private ScheduleItemRepository scheduleRepository;
    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AdminController adminController;

    // ==================== ГРУППЫ ====================
    @Test
    void testGetAllGroups() {
        Group g1 = new Group(1L, "ИВТ-31", "ФИТ", 2026);
        Group g2 = new Group(2L, "ИВТ-32", "ФИТ", 2025);
        when(groupRepository.findAll()).thenReturn(Arrays.asList(g1, g2));

        List<Group> result = adminController.getAllGroups();

        assertEquals(2, result.size());
        verify(groupRepository, times(1)).findAll();
    }

    @Test
    void testCreateGroup() {
        Group newGroup = new Group(null, "ПИ-41", "ФИТ", 2026);
        Group savedGroup = new Group(3L, "ПИ-41", "ФИТ", 2026);
        when(groupRepository.save(any(Group.class))).thenReturn(savedGroup);

        Group result = adminController.createGroup(newGroup);

        assertNotNull(result.getId());
        verify(groupRepository, times(1)).save(any(Group.class));
    }

    @Test
    void testDeleteGroup() {
        Long groupId = 1L;
        doNothing().when(groupRepository).deleteById(groupId);

        adminController.deleteGroup(groupId);

        verify(groupRepository, times(1)).deleteById(groupId);
    }

    // ==================== ПРЕДМЕТЫ ====================
    @Test
    void testGetAllSubjects() {
        Subject s1 = new Subject(1L, "Java", null, null, 5);
        Subject s2 = new Subject(2L, "Python", null, null, 4);
        when(subjectRepository.findAll()).thenReturn(Arrays.asList(s1, s2));

        List<Subject> result = adminController.getAllSubjects();

        assertEquals(2, result.size());
        verify(subjectRepository, times(1)).findAll();
    }

    @Test
    void testCreateSubject() {
        Subject newSubject = new Subject(null, "Java", null, null, 5);
        Subject savedSubject = new Subject(1L, "Java", null, null, 5);
        when(subjectRepository.save(any(Subject.class))).thenReturn(savedSubject);

        Subject result = adminController.createSubject(newSubject);

        assertNotNull(result.getId());
        verify(subjectRepository, times(1)).save(any(Subject.class));
    }

    @Test
    void testDeleteSubject() {
        Long subjectId = 1L;
        doNothing().when(subjectRepository).deleteById(subjectId);

        adminController.deleteSubject(subjectId);

        verify(subjectRepository, times(1)).deleteById(subjectId);
    }

    // ==================== АУДИТОРИИ ====================
    @Test
    void testGetAllAudiences() {
        Audience a1 = new Audience(1L, "101", 30, "Главный");
        Audience a2 = new Audience(2L, "102", 40, "Главный");
        when(audienceRepository.findAll()).thenReturn(Arrays.asList(a1, a2));

        List<Audience> result = adminController.getAllAudiences();

        assertEquals(2, result.size());
        verify(audienceRepository, times(1)).findAll();
    }

    @Test
    void testCreateAudience() {
        Audience newAudience = new Audience(null, "101", 30, "Главный");
        Audience savedAudience = new Audience(1L, "101", 30, "Главный");
        when(audienceRepository.save(any(Audience.class))).thenReturn(savedAudience);

        Audience result = adminController.createAudience(newAudience);

        assertNotNull(result.getId());
        verify(audienceRepository, times(1)).save(any(Audience.class));
    }

    @Test
    void testDeleteAudience() {
        Long audienceId = 1L;
        doNothing().when(audienceRepository).deleteById(audienceId);

        adminController.deleteAudience(audienceId);

        verify(audienceRepository, times(1)).deleteById(audienceId);
    }

    // ==================== ПОЛЬЗОВАТЕЛИ ====================
    @Test
    void testGetAllUsers() {
        User u1 = new User();
        u1.setId(1L);
        u1.setUsername("admin");
        User u2 = new User();
        u2.setId(2L);
        u2.setUsername("user");
        when(userRepository.findAll()).thenReturn(Arrays.asList(u1, u2));

        List<User> result = adminController.getAllUsers();

        assertEquals(2, result.size());
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void testCreateStudent() {
        User student = new User();
        student.setUsername("student");
        student.setPassword("pass123");
        student.setEmail("student@mail.ru");

        Role userRole = new Role(1L, "USER", "Пользователь");
        when(passwordEncoder.encode("pass123")).thenReturn("encodedPass");
        when(roleRepository.findByName("USER")).thenReturn(Optional.of(userRole));
        when(userRepository.save(any(User.class))).thenReturn(student);

        User result = adminController.createStudent(student);

        assertNotNull(result);
        verify(passwordEncoder, times(1)).encode("pass123");
        verify(roleRepository, times(1)).findByName("USER");
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testCreateTeacher() {
        User teacher = new User();
        teacher.setUsername("teacher");
        teacher.setPassword("pass123");
        teacher.setEmail("teacher@mail.ru");

        Role teacherRole = new Role(2L, "TEACHER", "Преподаватель");
        Role userRole = new Role(1L, "USER", "Пользователь");
        when(passwordEncoder.encode("pass123")).thenReturn("encodedPass");
        when(roleRepository.findByName("TEACHER")).thenReturn(Optional.of(teacherRole));
        when(roleRepository.findByName("USER")).thenReturn(Optional.of(userRole));
        when(userRepository.save(any(User.class))).thenReturn(teacher);

        User result = adminController.createTeacher(teacher);

        assertNotNull(result);
        verify(passwordEncoder, times(1)).encode("pass123");
        verify(roleRepository, times(1)).findByName("TEACHER");
        verify(roleRepository, times(1)).findByName("USER");
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testDeleteUser() {
        Long userId = 1L;
        doNothing().when(userRepository).deleteById(userId);

        adminController.deleteUser(userId);

        verify(userRepository, times(1)).deleteById(userId);
    }

    // ==================== РАСПИСАНИЕ ====================
    @Test
    void testGetAllSchedule() {
        ScheduleItem item1 = new ScheduleItem();
        item1.setId(1L);
        ScheduleItem item2 = new ScheduleItem();
        item2.setId(2L);
        when(scheduleRepository.findAll()).thenReturn(Arrays.asList(item1, item2));

        List<ScheduleItem> result = adminController.getAllSchedule();

        assertEquals(2, result.size());
        verify(scheduleRepository, times(1)).findAll();
    }

    @Test
    void testDeleteScheduleItem() {
        Long itemId = 1L;
        doNothing().when(scheduleRepository).deleteById(itemId);

        adminController.deleteScheduleItem(itemId);

        verify(scheduleRepository, times(1)).deleteById(itemId);
    }
}
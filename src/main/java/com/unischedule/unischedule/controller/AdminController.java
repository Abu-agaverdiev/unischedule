package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.*;
import com.unischedule.unischedule.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final GroupRepository groupRepository;
    private final SubjectRepository subjectRepository;
    private final AudienceRepository audienceRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ScheduleItemRepository scheduleItemRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(GroupRepository groupRepository,
                           SubjectRepository subjectRepository,
                           AudienceRepository audienceRepository,
                           UserRepository userRepository,
                           RoleRepository roleRepository,
                           ScheduleItemRepository scheduleItemRepository,
                           PasswordEncoder passwordEncoder) {
        this.groupRepository = groupRepository;
        this.subjectRepository = subjectRepository;
        this.audienceRepository = audienceRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.scheduleItemRepository = scheduleItemRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ========== ГРУППЫ ==========
    @GetMapping("/groups")
    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    @PostMapping("/groups")
    public Group createGroup(@RequestBody Group group) {
        return groupRepository.save(group);
    }

    @DeleteMapping("/groups/{id}")
    public void deleteGroup(@PathVariable Long id) {
        groupRepository.deleteById(id);
    }

    // ========== ПРЕДМЕТЫ ==========
    @GetMapping("/subjects")
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @PostMapping("/subjects")
    public Subject createSubject(@RequestBody Subject subject) {
        return subjectRepository.save(subject);
    }

    @DeleteMapping("/subjects/{id}")
    public void deleteSubject(@PathVariable Long id) {
        subjectRepository.deleteById(id);
    }

    // ========== АУДИТОРИИ ==========
    @GetMapping("/audiences")
    public List<Audience> getAllAudiences() {
        return audienceRepository.findAll();
    }

    @PostMapping("/audiences")
    public Audience createAudience(@RequestBody Audience audience) {
        return audienceRepository.save(audience);
    }

    @DeleteMapping("/audiences/{id}")
    public void deleteAudience(@PathVariable Long id) {
        audienceRepository.deleteById(id);
    }

    // ========== ПОЛЬЗОВАТЕЛИ ==========
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping("/users/student")
    public User createStudent(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Роль USER не найдена"));
        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        user.setRoles(roles);
        return userRepository.save(user);
    }

    @PostMapping("/users/teacher")
    public User createTeacher(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role teacherRole = roleRepository.findByName("TEACHER")
                .orElseThrow(() -> new RuntimeException("Роль TEACHER не найдена"));
        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Роль USER не найдена"));
        Set<Role> roles = new HashSet<>();
        roles.add(teacherRole);
        roles.add(userRole);
        user.setRoles(roles);
        return userRepository.save(user);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
    }

    // ========== РАСПИСАНИЕ ==========
    @GetMapping("/schedule")
    public List<ScheduleItem> getAllSchedule() {
        return scheduleItemRepository.findAll();
    }

    @GetMapping("/schedule/group/{groupId}")
    public List<ScheduleItem> getScheduleByGroup(@PathVariable Long groupId) {
        return scheduleItemRepository.findByGroupId(groupId);
    }

    @PostMapping("/schedule")
    public ScheduleItem createScheduleItem(@RequestBody Map<String, Object> payload) {
        ScheduleItem item = new ScheduleItem();

        // Группа (по названию)
        String groupName = (String) payload.get("group");
        Group group = groupRepository.findByName(groupName)
                .orElseThrow(() -> new RuntimeException("Группа не найдена: " + groupName));
        item.setGroup(group);

        // Предмет (по названию)
        String subjectName = (String) payload.get("subject");
        Subject subject = subjectRepository.findByName(subjectName)
                .orElseThrow(() -> new RuntimeException("Предмет не найден: " + subjectName));
        item.setSubject(subject);

        // Преподаватель (по логину)
        String teacherLogin = (String) payload.get("teacher");
        User teacher = userRepository.findByUsername(teacherLogin)
                .orElseThrow(() -> new RuntimeException("Преподаватель не найден: " + teacherLogin));
        item.setTeacher(teacher);

        // Аудитория (по номеру комнаты)
        String roomNumber = (String) payload.get("room");
        Audience audience = audienceRepository.findByNumber(roomNumber)
                .orElseGet(() -> {
                    Audience newAudience = new Audience();
                    newAudience.setNumber(roomNumber);
                    return audienceRepository.save(newAudience);
                });
        item.setAudience(audience);

        // Дата и время (datetime)
        String datetimeStr = (String) payload.get("datetime");
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        LocalDateTime datetime = LocalDateTime.parse(datetimeStr, formatter);
        item.setStartTime(datetime.toLocalTime());
        item.setEndTime(datetime.toLocalTime().plusHours(1).plusMinutes(30));

        return scheduleItemRepository.save(item);
    }

    @DeleteMapping("/schedule/{id}")
    public void deleteScheduleItem(@PathVariable Long id) {
        scheduleItemRepository.deleteById(id);
    }
}
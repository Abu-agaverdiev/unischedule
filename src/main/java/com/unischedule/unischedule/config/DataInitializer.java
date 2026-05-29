package com.unischedule.unischedule.config;

import com.unischedule.unischedule.entity.*;
import com.unischedule.unischedule.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private AudienceRepository audienceRepository;
    @Autowired
    private ScheduleItemRepository scheduleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // ===== РОЛИ (СОЗДАЁМ БЕЗ СПИСКА USERS) =====
        if (roleRepository.count() == 0) {
            Role adminRole = new Role();
            adminRole.setName("ADMIN");
            adminRole.setDescription("Администратор");
            roleRepository.save(adminRole);

            Role teacherRole = new Role();
            teacherRole.setName("TEACHER");
            teacherRole.setDescription("Преподаватель");
            roleRepository.save(teacherRole);

            Role studentRole = new Role();
            studentRole.setName("STUDENT");
            studentRole.setDescription("Студент");
            roleRepository.save(studentRole);

            System.out.println("✅ Роли созданы");
        }

        // ===== АДМИНИСТРАТОР =====
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@mail.ru");
            admin.setFirstName("Админ");
            admin.setLastName("Админов");
            // Добавляем роль администратору
            Role adminRole = roleRepository.findByName("ADMIN").orElse(null);
            if (adminRole != null) {
                admin.getRoles().add(adminRole);
            }
            userRepository.save(admin);
            System.out.println("✅ Администратор создан");
        }

        // ===== ГРУППЫ =====
        if (groupRepository.count() == 0) {
            Group group1 = new Group();
            group1.setName("ИВТ-31");
            group1.setFaculty("ФИТ");
            group1.setYear(2026);
            groupRepository.save(group1);

            Group group2 = new Group();
            group2.setName("ИВТ-32");
            group2.setFaculty("ФИТ");
            group2.setYear(2026);
            groupRepository.save(group2);

            Group group3 = new Group();
            group3.setName("ПИ-41");
            group3.setFaculty("ФИТ");
            group3.setYear(2026);
            groupRepository.save(group3);

            System.out.println("✅ Группы созданы");
        }

        // ===== ПРЕДМЕТЫ =====
        if (subjectRepository.count() == 0) {
            Subject subject1 = new Subject();
            subject1.setName("Java");
            subject1.setCredits(5);
            subjectRepository.save(subject1);

            Subject subject2 = new Subject();
            subject2.setName("Web разработка");
            subject2.setCredits(4);
            subjectRepository.save(subject2);

            Subject subject3 = new Subject();
            subject3.setName("Базы данных");
            subject3.setCredits(5);
            subjectRepository.save(subject3);

            Subject subject4 = new Subject();
            subject4.setName("Высшая математика");
            subject4.setCredits(6);
            subjectRepository.save(subject4);

            Subject subject5 = new Subject();
            subject5.setName("Физика");
            subject5.setCredits(4);
            subjectRepository.save(subject5);

            System.out.println("✅ Предметы созданы");
        }

        // ===== АУДИТОРИИ =====
        if (audienceRepository.count() == 0) {
            Audience aud1 = new Audience();
            aud1.setNumber("101");
            aud1.setCapacity(30);
            aud1.setBuilding("Главный корпус");
            audienceRepository.save(aud1);

            Audience aud2 = new Audience();
            aud2.setNumber("102");
            aud2.setCapacity(30);
            aud2.setBuilding("Главный корпус");
            audienceRepository.save(aud2);

            Audience aud3 = new Audience();
            aud3.setNumber("201");
            aud3.setCapacity(40);
            aud3.setBuilding("Главный корпус");
            audienceRepository.save(aud3);

            Audience aud4 = new Audience();
            aud4.setNumber("301");
            aud4.setCapacity(25);
            aud4.setBuilding("Лабораторный корпус");
            audienceRepository.save(aud4);

            Audience aud5 = new Audience();
            aud5.setNumber("Л-202");
            aud5.setCapacity(20);
            aud5.setBuilding("Лабораторный корпус");
            audienceRepository.save(aud5);

            System.out.println("✅ Аудитории созданы");
        }

        // ===== ПРЕПОДАВАТЕЛИ =====
        Role teacherRole = roleRepository.findByName("TEACHER").orElse(null);

        if (userRepository.findByUsername("ivanov").isEmpty() && teacherRole != null) {
            User ivanov = new User();
            ivanov.setUsername("ivanov");
            ivanov.setPassword(passwordEncoder.encode("pass123"));
            ivanov.setEmail("ivanov@mail.ru");
            ivanov.setFirstName("Иван");
            ivanov.setLastName("Иванов");
            ivanov.getRoles().add(teacherRole);
            userRepository.save(ivanov);
            System.out.println("✅ Преподаватель Иванов создан");
        }

        if (userRepository.findByUsername("petrova").isEmpty() && teacherRole != null) {
            User petrova = new User();
            petrova.setUsername("petrova");
            petrova.setPassword(passwordEncoder.encode("pass123"));
            petrova.setEmail("petrova@mail.ru");
            petrova.setFirstName("Петр");
            petrova.setLastName("Петров");
            petrova.getRoles().add(teacherRole);
            userRepository.save(petrova);
            System.out.println("✅ Преподаватель Петрова создан");
        }

        if (userRepository.findByUsername("sidorov").isEmpty() && teacherRole != null) {
            User sidorov = new User();
            sidorov.setUsername("sidorov");
            sidorov.setPassword(passwordEncoder.encode("pass123"));
            sidorov.setEmail("sidorov@mail.ru");
            sidorov.setFirstName("Сидор");
            sidorov.setLastName("Сидоров");
            sidorov.getRoles().add(teacherRole);
            userRepository.save(sidorov);
            System.out.println("✅ Преподаватель Сидоров создан");
        }

        // ===== СТУДЕНТЫ =====
        Role studentRole = roleRepository.findByName("STUDENT").orElse(null);
        Group groupIvt31 = groupRepository.findByName("ИВТ-31").orElse(null);
        Group groupIvt32 = groupRepository.findByName("ИВТ-32").orElse(null);
        Group groupPi41 = groupRepository.findByName("ПИ-41").orElse(null);

        if (userRepository.findByUsername("student_ivt31").isEmpty() && studentRole != null && groupIvt31 != null) {
            User student1 = new User();
            student1.setUsername("student_ivt31");
            student1.setPassword(passwordEncoder.encode("stud123"));
            student1.setEmail("student31@mail.ru");
            student1.setFirstName("Студент");
            student1.setLastName("ИВТ-31");
            student1.getRoles().add(studentRole);
            student1.setGroup(groupIvt31);
            userRepository.save(student1);
            System.out.println("✅ Студент ИВТ-31 создан");
        }

        if (userRepository.findByUsername("student_ivt32").isEmpty() && studentRole != null && groupIvt32 != null) {
            User student2 = new User();
            student2.setUsername("student_ivt32");
            student2.setPassword(passwordEncoder.encode("stud123"));
            student2.setEmail("student32@mail.ru");
            student2.setFirstName("Студент");
            student2.setLastName("ИВТ-32");
            student2.getRoles().add(studentRole);
            student2.setGroup(groupIvt32);
            userRepository.save(student2);
            System.out.println("✅ Студент ИВТ-32 создан");
        }

        if (userRepository.findByUsername("student_pi41").isEmpty() && studentRole != null && groupPi41 != null) {
            User student3 = new User();
            student3.setUsername("student_pi41");
            student3.setPassword(passwordEncoder.encode("stud123"));
            student3.setEmail("student41@mail.ru");
            student3.setFirstName("Студент");
            student3.setLastName("ПИ-41");
            student3.getRoles().add(studentRole);
            student3.setGroup(groupPi41);
            userRepository.save(student3);
            System.out.println("✅ Студент ПИ-41 создан");
        }
    }
}
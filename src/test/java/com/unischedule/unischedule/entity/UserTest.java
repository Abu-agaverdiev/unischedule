package com.unischedule.unischedule.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private User user;
    private Role role;
    private Group group;

    @BeforeEach
    void setUp() {
        user = new User();
        role = new Role();
        group = new Group();

        role.setId(1L);
        role.setName("STUDENT");

        group.setId(1L);
        group.setName("ИВТ-31");
        group.setYear(2026);
    }

    @Test
    void testNoArgsConstructor() {
        User emptyUser = new User();
        assertNotNull(emptyUser);
        assertNull(emptyUser.getId());
        assertNull(emptyUser.getUsername());
        assertNull(emptyUser.getPassword());
        assertNull(emptyUser.getEmail());
        assertNotNull(emptyUser.getRoles());
        assertTrue(emptyUser.getRoles().isEmpty());
        assertNotNull(emptyUser.getScheduleItems());
        assertTrue(emptyUser.getScheduleItems().isEmpty());
    }

    @Test
    void testAllArgsConstructor() {
        Set<Role> roles = new HashSet<>();
        roles.add(role);

        User fullUser = new User(1L, "admin", "admin123", "admin@mail.ru",
                "Админ", "Админов", group, roles, new ArrayList<>(),
                new ArrayList<>(), new ArrayList<>());

        assertEquals(1L, fullUser.getId());
        assertEquals("admin", fullUser.getUsername());
        assertEquals("admin123", fullUser.getPassword());
        assertEquals("admin@mail.ru", fullUser.getEmail());
        assertEquals("Админ", fullUser.getFirstName());
        assertEquals("Админов", fullUser.getLastName());
        assertEquals(group, fullUser.getGroup());
        assertEquals(1, fullUser.getRoles().size());
    }

    @Test
    void testSettersAndGetters() {
        user.setId(1L);
        user.setUsername("admin");
        user.setPassword("admin123");
        user.setEmail("admin@mail.ru");
        user.setFirstName("Админ");
        user.setLastName("Админов");
        user.setGroup(group);

        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);

        assertEquals(1L, user.getId());
        assertEquals("admin", user.getUsername());
        assertEquals("admin123", user.getPassword());
        assertEquals("admin@mail.ru", user.getEmail());
        assertEquals("Админ", user.getFirstName());
        assertEquals("Админов", user.getLastName());
        assertEquals(group, user.getGroup());
        assertEquals(1, user.getRoles().size());
        assertTrue(user.getRoles().contains(role));
    }

    @Test
    void testRolesCollection() {
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);

        assertFalse(user.getRoles().isEmpty());
        assertEquals(1, user.getRoles().size());
    }

    @Test
    void testAddRole() {
        user.getRoles().add(role);
        assertEquals(1, user.getRoles().size());
        assertTrue(user.getRoles().contains(role));
    }

    @Test
    void testGroupRelation() {
        user.setGroup(group);
        assertNotNull(user.getGroup());
        assertEquals(1L, user.getGroup().getId());
        assertEquals("ИВТ-31", user.getGroup().getName());
    }

    @Test
    void testScheduleItemsCollection() {
        assertNotNull(user.getScheduleItems());
        assertTrue(user.getScheduleItems().isEmpty());

        ScheduleItem item = new ScheduleItem();
        user.getScheduleItems().add(item);
        assertEquals(1, user.getScheduleItems().size());
    }

    @Test
    void testSubstitutionsAsOriginalCollection() {
        assertNotNull(user.getSubstitutionsAsOriginal());
        assertTrue(user.getSubstitutionsAsOriginal().isEmpty());
    }

    @Test
    void testSubstitutionsAsSubstituteCollection() {
        assertNotNull(user.getSubstitutionsAsSubstitute());
        assertTrue(user.getSubstitutionsAsSubstitute().isEmpty());
    }

    @Test
    void testGetAuthorities() {
        Set<Role> roles = new HashSet<>();
        Role adminRole = new Role();
        adminRole.setId(1L);
        adminRole.setName("ADMIN");
        roles.add(adminRole);
        user.setRoles(roles);

        var authorities = user.getAuthorities();

        assertNotNull(authorities);
        assertFalse(authorities.isEmpty());
        assertTrue(authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
    }

    @Test
    void testGetAuthoritiesWithNoRoles() {
        user.setRoles(new HashSet<>());
        var authorities = user.getAuthorities();
        assertNotNull(authorities);
        assertTrue(authorities.isEmpty());
    }

    @Test
    void testAccountNonExpired() {
        assertTrue(user.isAccountNonExpired());
    }

    @Test
    void testAccountNonLocked() {
        assertTrue(user.isAccountNonLocked());
    }

    @Test
    void testCredentialsNonExpired() {
        assertTrue(user.isCredentialsNonExpired());
    }

    @Test
    void testIsEnabled() {
        assertTrue(user.isEnabled());
    }

    @Test
    void testEqualsAndHashCode() {
        User user1 = new User();
        user1.setId(1L);
        user1.setUsername("admin");

        User user2 = new User();
        user2.setId(1L);
        user2.setUsername("admin");

        User user3 = new User();
        user3.setId(2L);
        user3.setUsername("user");

        assertEquals(user1, user2);
        assertNotEquals(user1, user3);
        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    void testToString() {
        user.setId(1L);
        user.setUsername("admin");
        String str = user.toString();
        assertNotNull(str);
        assertTrue(str.contains("admin"));
    }
}
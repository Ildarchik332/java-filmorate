package ru.yandex.practicum.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.filmorate.controller.UserController;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.User;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class UserControllerValidationTest {

    private UserController controller;

    @BeforeEach
    void setUp() {
        controller = new UserController();
    }

    private User validUser() {
        User u = new User();
        u.setEmail("user@example.com");
        u.setLogin("login123");
        u.setName("Name");
        u.setBirthday(LocalDate.of(1990, 1, 1));
        return u;
    }

    @Test
    void shouldCreateValidUser() {
        User created = controller.create(validUser());
        assertNotNull(created.getId());
    }

    @Test
    void shouldFailWhenEmailNull() {
        User u = validUser();
        u.setEmail(null);
        assertThrows(ValidationException.class, () -> controller.create(u));
    }

    @Test
    void shouldFailWhenEmailBlank() {
        User u = validUser();
        u.setEmail("   ");
        assertThrows(ValidationException.class, () -> controller.create(u));
    }

    @Test
    void shouldFailWhenEmailWithoutAt() {
        User u = validUser();
        u.setEmail("userexample.com");
        assertThrows(ValidationException.class, () -> controller.create(u));
    }

    @Test
    void shouldFailWhenLoginNull() {
        User u = validUser();
        u.setLogin(null);
        assertThrows(ValidationException.class, () -> controller.create(u));
    }

    @Test
    void shouldFailWhenLoginBlank() {
        User u = validUser();
        u.setLogin("   ");
        assertThrows(ValidationException.class, () -> controller.create(u));
    }

    @Test
    void shouldFailWhenLoginContainsSpace() {
        User u = validUser();
        u.setLogin("user name");
        assertThrows(ValidationException.class, () -> controller.create(u));
    }

    @Test
    void shouldSetNameFromLoginWhenNameBlank() {
        User u = validUser();
        u.setName("   ");
        User created = controller.create(u);
        assertEquals("login123", created.getName());
    }

    @Test
    void shouldSetNameFromLoginWhenNameNull() {
        User u = validUser();
        u.setName(null);
        User created = controller.create(u);
        assertEquals("login123", created.getName());
    }

    @Test
    void shouldAllowBirthdayToday() {
        User u = validUser();
        u.setBirthday(LocalDate.now());
        assertDoesNotThrow(() -> controller.create(u));
    }

    @Test
    void shouldFailWhenBirthdayTomorrow() {
        User u = validUser();
        u.setBirthday(LocalDate.now().plusDays(1));
        assertThrows(ValidationException.class, () -> controller.create(u));
    }
}
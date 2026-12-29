package ru.yandex.practicum.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.filmorate.controller.FilmController;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.Film;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FilmControllerValidationTest {

    private FilmController controller;

    @BeforeEach
    void setUp() {
        controller = new FilmController();
    }

    private Film validFilm() {
        Film f = new Film();
        f.setName("Valid Film");
        f.setDescription("Some description");
        f.setReleaseDate(LocalDate.of(2000, 1, 1));
        f.setDuration(120);
        return f;
    }

    @Test
    void shouldCreateValidFilm() {
        Film created = controller.create(validFilm());
        assertNotNull(created.getId());
        assertEquals("Valid Film", created.getName());
    }

    @Test
    void shouldFailWhenNameIsNull() {
        Film f = validFilm();
        f.setName(null);
        assertThrows(ValidationException.class, () -> controller.create(f));
    }

    @Test
    void shouldFailWhenNameIsBlank() {
        Film f = validFilm();
        f.setName("   ");
        assertThrows(ValidationException.class, () -> controller.create(f));
    }

    @Test
    void shouldAllowDescriptionExactly200Chars() {
        Film f = validFilm();
        f.setDescription("a".repeat(200));
        assertDoesNotThrow(() -> controller.create(f));
    }

    @Test
    void shouldFailWhenDescription201Chars() {
        Film f = validFilm();
        f.setDescription("a".repeat(201));
        assertThrows(ValidationException.class, () -> controller.create(f));
    }

    @Test
    void shouldAllowReleaseDate1895_12_28() {
        Film f = validFilm();
        f.setReleaseDate(LocalDate.of(1900, 12, 31));
        assertDoesNotThrow(() -> controller.create(f));
    }

    @Test
    void shouldFailWhenReleaseDate1895_12_27() {
        Film f = validFilm();
        f.setReleaseDate(LocalDate.of(1900, 12, 30));
        assertThrows(ValidationException.class, () -> controller.create(f));
    }

    @Test
    void shouldFailWhenDurationZero() {
        Film f = validFilm();
        f.setDuration(0);
        assertThrows(ValidationException.class, () -> controller.create(f));
    }

    @Test
    void shouldFailWhenDurationNegative() {
        Film f = validFilm();
        f.setDuration(-10);
        assertThrows(ValidationException.class, () -> controller.create(f));
    }

    @Test
    void shouldAllowDurationOne() {
        Film f = validFilm();
        f.setDuration(1);
        assertDoesNotThrow(() -> controller.create(f));
    }
}
package com.example.library.service;

import com.example.library.dto.request.AuthorRq;
import com.example.library.dto.response.AuthorRs;
import com.example.library.mapper.AuthorMapper;
import com.example.library.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AuthorServiceTest {
    private AuthorService service;

    @BeforeEach
    void setUp() {
        AuthorRepository repository = new AuthorRepository();
        AuthorMapper mapper = new AuthorMapper();
        service = new AuthorService(repository, mapper);
    }

    @Test
    void findAll_ReturnsNotEmptyList() {
        List<AuthorRs> authors = service.findAll();
        assertFalse(authors.isEmpty());
    }

    @Test
    void create_SavesAndReturnsAuthor() {
        AuthorRq rq = new AuthorRq();
        rq.setFirstName("Тест");
        rq.setLastName("Тестов");
        rq.setBirthYear(2000);

        AuthorRs created = service.create(rq);
        assertNotNull(created.getId());
        assertEquals("Тест", created.getFirstName());
    }

    @Test
    void update_ChangesFields() {
        AuthorRq rq = new AuthorRq();
        rq.setFirstName("Старое");
        rq.setLastName("Имя");
        rq.setBirthYear(1900);
        AuthorRs created = service.create(rq);

        AuthorRq updateRq = new AuthorRq();
        updateRq.setFirstName("Новое");
        updateRq.setLastName("Имя");
        updateRq.setBirthYear(2001);

        AuthorRs updated = service.update(created.getId(), updateRq);
        assertEquals("Новое", updated.getFirstName());
        assertEquals(2001, updated.getBirthYear());
    }

    @Test
    void delete_RemovesAuthor() {
        AuthorRq rq = new AuthorRq();
        rq.setFirstName("Удаляемый");
        rq.setLastName("Автор");
        rq.setBirthYear(1980);
        AuthorRs created = service.create(rq);

        service.delete(created.getId());
        assertThrows(RuntimeException.class, () -> service.findById(created.getId()));
    }
}
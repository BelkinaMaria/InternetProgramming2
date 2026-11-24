package com.example.library.service;

import com.example.library.dto.request.AuthorRq;
import com.example.library.dto.response.AuthorRs;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AuthorServiceTest {

    @Autowired
    private AuthorService service;

    @Test
    @Order(1)
    void createAndGetTest() {
        AuthorRq rq = new AuthorRq("Лев", "Толстой", 1828);
        AuthorRs created = service.create(rq);

        assertNotNull(created.id());
        assertEquals("Лев", created.firstName());

        AuthorRs fetched = service.get(created.id());
        assertEquals(created.id(), fetched.id());
        assertEquals("Толстой", fetched.lastName());
    }

    @Test
    @Order(2)
    void getAllTest() {
        assertFalse(service.getAll().isEmpty());
    }

    @Test
    @Order(3)
    void updateTest() {
        AuthorRs created = service.create(new AuthorRq("Иван", "Иванов", 1900));
        AuthorRq updateRq = new AuthorRq("Пётр", "Петров", 1950);

        AuthorRs updated = service.update(created.id(), updateRq);

        assertEquals("Пётр", updated.firstName());
        assertEquals(1950, updated.birthYear());
    }

    @Test
    @Order(4)
    void deleteTest() {
        AuthorRs created = service.create(new AuthorRq("Удаляемый", "Автор", 2000));
        service.delete(created.id());

        assertThrows(RuntimeException.class, () -> service.get(created.id()));
    }
}
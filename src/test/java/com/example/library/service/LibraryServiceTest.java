package com.example.library.service;

import com.example.library.dto.request.LibraryRq;
import com.example.library.dto.response.LibraryRs;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class LibraryServiceTest {

    @Autowired
    private LibraryService service;

    @Test
    @Order(1)
    void createAndGetTest() {
        LibraryRq rq = new LibraryRq("Центральная", "ул. Ленина, 1");
        LibraryRs created = service.create(rq);

        assertNotNull(created.id());
        assertEquals("Центральная", created.name());

        LibraryRs fetched = service.get(created.id());
        assertEquals(created.id(), fetched.id());
        assertEquals("ул. Ленина, 1", fetched.address());
    }

    @Test
    @Order(2)
    void getAllTest() {
        assertFalse(service.getAll().isEmpty());
    }

    @Test
    @Order(3)
    void updateTest() {
        LibraryRs created = service.create(new LibraryRq("Старая", "Старый адрес"));
        LibraryRq updateRq = new LibraryRq("Новая", "Новый адрес");

        LibraryRs updated = service.update(created.id(), updateRq);

        assertEquals("Новая", updated.name());
        assertEquals("Новый адрес", updated.address());
    }

    @Test
    @Order(4)
    void deleteTest() {
        LibraryRs created = service.create(new LibraryRq("Удаляемая", "Адрес"));
        service.delete(created.id());

        assertThrows(RuntimeException.class, () -> service.get(created.id()));
    }
}
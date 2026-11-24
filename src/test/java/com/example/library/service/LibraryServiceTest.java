package com.example.library.service;

import com.example.library.dto.request.LibraryRq;
import com.example.library.dto.response.LibraryRs;
import com.example.library.mapper.LibraryMapper;
import com.example.library.repository.LibraryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {
    private LibraryService service;

    @BeforeEach
    void setUp() {
        LibraryRepository repository = new LibraryRepository();
        LibraryMapper mapper = new LibraryMapper();
        service = new LibraryService(repository, mapper);
    }

    @Test
    void findAll_ReturnsNotEmptyList() {
        List<LibraryRs> libraries = service.findAll();
        assertFalse(libraries.isEmpty());
    }

    @Test
    void create_SavesAndReturnsLibrary() {
        LibraryRq rq = new LibraryRq();
        rq.setName("Новая библиотека");
        rq.setAddress("ул. Пушкина, 10");

        LibraryRs created = service.create(rq);
        assertNotNull(created.getId());
        assertEquals("Новая библиотека", created.getName());
    }

    @Test
    void update_ChangesFields() {
        LibraryRq rq = new LibraryRq();
        rq.setName("Старое имя");
        rq.setAddress("Старый адрес");
        LibraryRs created = service.create(rq);

        LibraryRq updateRq = new LibraryRq();
        updateRq.setName("Новое имя");
        updateRq.setAddress("Новый адрес");

        LibraryRs updated = service.update(created.getId(), updateRq);
        assertEquals("Новое имя", updated.getName());
        assertEquals("Новый адрес", updated.getAddress());
    }

    @Test
    void delete_RemovesLibrary() {
        LibraryRq rq = new LibraryRq();
        rq.setName("Удаляемая");
        rq.setAddress("Адрес");
        LibraryRs created = service.create(rq);

        service.delete(created.getId());
        assertThrows(RuntimeException.class, () -> service.findById(created.getId()));
    }
}
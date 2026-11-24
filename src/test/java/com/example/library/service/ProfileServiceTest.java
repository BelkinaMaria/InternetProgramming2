package com.example.library.service;

import com.example.library.dto.request.ProfileRq;
import com.example.library.dto.response.ProfileRs;
import com.example.library.mapper.AuthorMapper;
import com.example.library.mapper.BookMapper;
import com.example.library.mapper.LibraryMapper;
import com.example.library.mapper.ProfileMapper;
import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import com.example.library.repository.ProfileRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProfileServiceTest {
    private ProfileService service;
    private BookRepository bookRepository;
    private Long bookId;

    @BeforeEach
    void setUp() {
        ProfileRepository profileRepository = new ProfileRepository();
        bookRepository = new BookRepository();

        Book book = bookRepository.save(new Book("Книга для профиля", 2021, null, null));
        bookId = book.getId();

        ProfileMapper mapper = new ProfileMapper(
                new BookMapper(new AuthorMapper(), new LibraryMapper())
        );

        service = new ProfileService(profileRepository, bookRepository, mapper);
    }

    @Test
    void findAll_ReturnsNotEmptyList() {
        List<ProfileRs> profiles = service.findAll();
        assertFalse(profiles.isEmpty());
    }

    @Test
    void create_SavesAndReturnsProfile() {
        ProfileRq rq = new ProfileRq();
        rq.setName("Тестовый Профиль");
        rq.setEmail("test@example.com");
        rq.setBorrowedBookIds(Collections.singletonList(bookId));

        ProfileRs created = service.create(rq);

        assertNotNull(created.getId());
        assertEquals("Тестовый Профиль", created.getName());
        assertFalse(created.getBorrowedBooks().isEmpty());
        assertEquals(bookId, created.getBorrowedBooks().get(0).getId());
    }

    @Test
    void update_ChangesFields() {
        ProfileRq rq = new ProfileRq();
        rq.setName("Старый профиль");
        rq.setEmail("old@example.com");
        ProfileRs created = service.create(rq);

        ProfileRq updateRq = new ProfileRq();
        updateRq.setName("Новый профиль");
        updateRq.setEmail("new@example.com");

        ProfileRs updated = service.update(created.getId(), updateRq);
        assertEquals("Новый профиль", updated.getName());
        assertEquals("new@example.com", updated.getEmail());
    }

    @Test
    void delete_RemovesProfile() {
        ProfileRq rq = new ProfileRq();
        rq.setName("Удаляемый");
        rq.setEmail("delete@example.com");
        ProfileRs created = service.create(rq);

        service.delete(created.getId());
        assertThrows(RuntimeException.class, () -> service.findById(created.getId()));
    }
}
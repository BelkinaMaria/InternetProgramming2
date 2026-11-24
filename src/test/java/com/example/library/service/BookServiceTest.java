package com.example.library.service;

import com.example.library.dto.request.AuthorRq;
import com.example.library.dto.request.BookRq;
import com.example.library.dto.request.LibraryRq;
import com.example.library.dto.response.AuthorRs;
import com.example.library.dto.response.BookRs;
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
class BookServiceTest {

    @Autowired
    private BookService bookService;
    @Autowired
    private AuthorService authorService;
    @Autowired
    private LibraryService libraryService;

    @Test
    @Order(1)
    void createAndGetTest() {
        AuthorRs author = authorService.create(new AuthorRq("Тест", "Автор", 1990));
        LibraryRs library = libraryService.create(new LibraryRq("Тестовая", "Адрес"));

        BookRq rq = new BookRq("Тестовая книга", 2020, author.id(), library.id());
        BookRs created = bookService.create(rq);

        assertNotNull(created.id());
        assertEquals("Тестовая книга", created.title());
        assertEquals(author.id(), created.author().id());

        BookRs fetched = bookService.get(created.id());
        assertEquals(created.id(), fetched.id());
        assertEquals("Тестовая", fetched.library().name());
    }

    @Test
    @Order(2)
    void getAllTest() {
        assertFalse(bookService.getAll().isEmpty());
    }

    @Test
    @Order(3)
    void updateTest() {
        BookRs created = bookService.getAll().get(0);
        BookRq updateRq = new BookRq("Обновлённая книга", 2024, created.author().id(), created.library().id());

        BookRs updated = bookService.update(created.id(), updateRq);

        assertEquals("Обновлённая книга", updated.title());
        assertEquals(2024, updated.year());
    }

    @Test
    @Order(4)
    void deleteTest() {
        BookRs created = bookService.getAll().get(0);
        bookService.delete(created.id());

        assertThrows(RuntimeException.class, () -> bookService.get(created.id()));
    }
}
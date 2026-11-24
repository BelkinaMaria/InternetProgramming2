package com.example.library.service;

import com.example.library.dto.request.AuthorRq;
import com.example.library.dto.request.BookRq;
import com.example.library.dto.request.LibraryRq;
import com.example.library.dto.request.ProfileRq;
import com.example.library.dto.response.AuthorRs;
import com.example.library.dto.response.BookRs;
import com.example.library.dto.response.LibraryRs;
import com.example.library.dto.response.ProfileRs;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProfileServiceTest {

    @Autowired
    private ProfileService service;
    @Autowired
    private BookService bookService;
    @Autowired
    private AuthorService authorService;
    @Autowired
    private LibraryService libraryService;

    @Test
    @Order(1)
    void createAndGetTest() {
        AuthorRs author = authorService.create(new AuthorRq("Иван", "Бунин", 1870));
        LibraryRs library = libraryService.create(new LibraryRq("Библиотека", "Адрес"));
        BookRs book = bookService.create(new BookRq("Книга", 1900, author.id(), library.id()));

        ProfileRq rq = new ProfileRq("Читатель", "reader@mail.ru", List.of(book.id()));
        ProfileRs created = service.create(rq);

        assertNotNull(created.id());
        assertEquals("Читатель", created.name());
        assertFalse(created.borrowedBooks().isEmpty());
        assertEquals(book.id(), created.borrowedBooks().get(0).id());
    }

    @Test
    @Order(2)
    void getAllTest() {
        assertFalse(service.getAll().isEmpty());
    }

    @Test
    @Order(3)
    void updateTest() {
        ProfileRs created = service.getAll().get(0);
        ProfileRq updateRq = new ProfileRq("Новый Читатель", "new@mail.ru", created.borrowedBooks().stream().map(BookRs::id).toList());

        ProfileRs updated = service.update(created.id(), updateRq);

        assertEquals("Новый Читатель", updated.name());
        assertEquals("new@mail.ru", updated.email());
    }

    @Test
    @Order(4)
    void deleteTest() {
        ProfileRs created = service.getAll().get(0);
        service.delete(created.id());

        assertThrows(RuntimeException.class, () -> service.get(created.id()));
    }
}
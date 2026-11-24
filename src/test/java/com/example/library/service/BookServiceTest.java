package com.example.library.service;

import com.example.library.dto.request.BookRq;
import com.example.library.dto.response.BookRs;
import com.example.library.mapper.AuthorMapper;
import com.example.library.mapper.BookMapper;
import com.example.library.mapper.LibraryMapper;
import com.example.library.model.Author;
import com.example.library.model.Library;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LibraryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookServiceTest {
    private BookService service;
    private AuthorRepository authorRepository;
    private LibraryRepository libraryRepository;
    private Long authorId;
    private Long libraryId;

    @BeforeEach
    void setUp() {
        BookRepository bookRepository = new BookRepository();
        authorRepository = new AuthorRepository();
        libraryRepository = new LibraryRepository();
        BookMapper mapper = new BookMapper(new AuthorMapper(), new LibraryMapper());

        service = new BookService(bookRepository, authorRepository, libraryRepository, mapper);

        Author author = authorRepository.save(new Author("Тест", "Автор", 1990));
        Library library = libraryRepository.save(new Library("Тестовая", "Адрес"));
        authorId = author.getId();
        libraryId = library.getId();
    }

    @Test
    void findAll_ReturnsNotEmptyList() {
        BookRq rq = createValidBookRq();
        service.create(rq);

        List<BookRs> books = service.findAll();
        assertFalse(books.isEmpty());
    }

    @Test
    void create_SavesAndReturnsBook() {
        BookRq rq = createValidBookRq();
        BookRs created = service.create(rq);

        assertNotNull(created.getId());
        assertEquals("Тестовая книга", created.getTitle());
        assertEquals(authorId, created.getAuthor().getId());
        assertEquals(libraryId, created.getLibrary().getId());
    }

    @Test
    void update_ChangesFields() {
        BookRq rq = createValidBookRq();
        BookRs created = service.create(rq);

        BookRq updateRq = new BookRq();
        updateRq.setTitle("Обновлённая книга");
        updateRq.setYear(2024);
        updateRq.setAuthorId(authorId);
        updateRq.setLibraryId(libraryId);

        BookRs updated = service.update(created.getId(), updateRq);
        assertEquals("Обновлённая книга", updated.getTitle());
        assertEquals(2024, updated.getYear());
    }

    @Test
    void delete_RemovesBook() {
        BookRq rq = createValidBookRq();
        BookRs created = service.create(rq);

        service.delete(created.getId());
        assertThrows(RuntimeException.class, () -> service.findById(created.getId()));
    }

    private BookRq createValidBookRq() {
        BookRq rq = new BookRq();
        rq.setTitle("Тестовая книга");
        rq.setYear(2020);
        rq.setAuthorId(authorId);
        rq.setLibraryId(libraryId);
        return rq;
    }
}
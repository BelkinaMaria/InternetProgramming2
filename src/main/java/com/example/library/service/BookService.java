package com.example.library.service;

import com.example.library.dto.request.BookRq;
import com.example.library.dto.response.BookRs;
import com.example.library.mapper.BookMapper;
import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.model.Library;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LibraryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final LibraryRepository libraryRepository;
    private final BookMapper mapper;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository,
                       LibraryRepository libraryRepository, BookMapper mapper) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.libraryRepository = libraryRepository;
        this.mapper = mapper;
    }

    public List<BookRs> findAll() {
        return mapper.toRsList(bookRepository.findAll());
    }

    public BookRs findById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Книга не найдена!!!"));
        return mapper.toRs(book);
    }

    public BookRs create(BookRq rq) {
        Author author = authorRepository.findById(rq.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Автор не найден!!!"));
        Library library = libraryRepository.findById(rq.getLibraryId())
                .orElseThrow(() -> new RuntimeException("Библиотека не найдена!!!"));

        Book book = mapper.toEntity(rq);
        book.setAuthor(author);
        book.setLibrary(library);
        return mapper.toRs(bookRepository.save(book));
    }

    public BookRs update(Long id, BookRq rq) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Книга не найдена!!!"));

        Author author = authorRepository.findById(rq.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Автор не найден!!!"));
        Library library = libraryRepository.findById(rq.getLibraryId())
                .orElseThrow(() -> new RuntimeException("Библиотека не найдена!!!"));

        book.setTitle(rq.getTitle());
        book.setYear(rq.getYear());
        book.setAuthor(author);
        book.setLibrary(library);
        return mapper.toRs(bookRepository.save(book));
    }

    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Книга не найдена!!!");
        }
        bookRepository.deleteById(id);
    }
}
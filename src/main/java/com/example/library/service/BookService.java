package com.example.library.service;

import com.example.library.api.PageRs;
import com.example.library.dto.request.BookRq;
import com.example.library.dto.response.BookRs;
import com.example.library.dto.response.LibraryStatsRs;
import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.model.Library;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LibraryRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final LibraryRepository libraryRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository,
                       LibraryRepository libraryRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.libraryRepository = libraryRepository;
    }

    public List<BookRs> getAll() {
        return BookRs.fromList(bookRepository.findAll());
    }

    public PageRs<BookRs> getAll(Pageable pageable) {
        return PageRs.from(bookRepository.findAll(pageable), BookRs::from);
    }

    public BookRs get(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Книга не найдена!!!"));
        return BookRs.from(book);
    }

    public BookRs create(BookRq rq) {
        Author author = authorRepository.findById(rq.authorId())
                .orElseThrow(() -> new RuntimeException("Автор не найден!!!"));
        Library library = libraryRepository.findById(rq.libraryId())
                .orElseThrow(() -> new RuntimeException("Библиотека не найдена!!!"));

        Book book = new Book(rq.title(), rq.year(), author, library);
        return BookRs.from(bookRepository.save(book));
    }

    public BookRs update(Long id, BookRq rq) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Книга не найдена!!!"));

        Author author = authorRepository.findById(rq.authorId())
                .orElseThrow(() -> new RuntimeException("Автор не найден!!!"));
        Library library = libraryRepository.findById(rq.libraryId())
                .orElseThrow(() -> new RuntimeException("Библиотека не найдена!!!"));

        book.setTitle(rq.title());
        book.setYear(rq.year());
        book.setAuthor(author);
        book.setLibrary(library);
        return BookRs.from(bookRepository.save(book));
    }

    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Книга не найдена!!!");
        }
        bookRepository.deleteById(id);
    }

    public List<LibraryStatsRs> getStatistics() {
        return bookRepository.getAllLibrariesStatistics().stream()
                .map(LibraryStatsRs::from)
                .toList();
    }
}
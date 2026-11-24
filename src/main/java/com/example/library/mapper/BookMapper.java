package com.example.library.mapper;

import com.example.library.dto.request.BookRq;
import com.example.library.dto.response.BookRs;
import com.example.library.model.Book;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookMapper implements CommonMapper<Book, BookRq, BookRs> {
    private final AuthorMapper authorMapper;
    private final LibraryMapper libraryMapper;

    public BookMapper(AuthorMapper authorMapper, LibraryMapper libraryMapper) {
        this.authorMapper = authorMapper;
        this.libraryMapper = libraryMapper;
    }

    @Override
    public Book toEntity(BookRq rq) {
        // Автор и библиотека устанавливаются в сервисе, так как нужен доступ к репозиториям.
        Book book = new Book();
        book.setTitle(rq.getTitle());
        book.setYear(rq.getYear());
        return book;
    }

    @Override
    public BookRs toRs(Book entity) {
        BookRs rs = new BookRs();
        rs.setId(entity.getId());
        rs.setTitle(entity.getTitle());
        rs.setYear(entity.getYear());
        if (entity.getAuthor() != null) {
            rs.setAuthor(authorMapper.toRs(entity.getAuthor()));
        }
        if (entity.getLibrary() != null) {
            rs.setLibrary(libraryMapper.toRs(entity.getLibrary()));
        }
        return rs;
    }

    @Override
    public List<BookRs> toRsList(List<Book> entities) {
        return entities.stream().map(this::toRs).collect(Collectors.toList());
    }
}
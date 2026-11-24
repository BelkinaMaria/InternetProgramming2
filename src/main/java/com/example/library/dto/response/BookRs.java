package com.example.library.dto.response;

import com.example.library.model.Book;

import java.util.List;
import java.util.stream.StreamSupport;

public record BookRs(
        Long id,
        String title,
        Integer year,
        AuthorRs author,
        LibraryRs library,
        Long profileId) {

    public static BookRs from(Book book) {
        return new BookRs(
                book.getId(),
                book.getTitle(),
                book.getYear(),
                book.getAuthor() != null ? AuthorRs.from(book.getAuthor()) : null,
                book.getLibrary() != null ? LibraryRs.from(book.getLibrary()) : null,
                book.getProfile() != null ? book.getProfile().getId() : null
        );
    }
    public static List<BookRs> fromList(Iterable<Book> entities) {
        return StreamSupport.stream(entities.spliterator(), false).map(BookRs::from).toList();
    }
}
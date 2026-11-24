package com.example.library.dto.response;

import com.example.library.model.Author;

import java.util.List;
import java.util.stream.StreamSupport;

public record AuthorRs(Long id, String firstName, String lastName, Integer birthYear) {
    public static AuthorRs from(Author author) {
        return new AuthorRs(author.getId(), author.getFirstName(), author.getLastName(), author.getBirthYear());
    }
    public static List<AuthorRs> fromList(Iterable<Author> entities) {
        return StreamSupport.stream(entities.spliterator(), false).map(AuthorRs::from).toList();
    }
}
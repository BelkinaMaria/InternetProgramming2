package com.example.library.repository;

import com.example.library.model.Author;
import org.springframework.stereotype.Repository;

@Repository
public class AuthorRepository extends MapRepository<Author> {
    public AuthorRepository() {
        save(new Author("Лев", "Толстой", 1828));
        save(new Author("Фёдор", "Достоевский", 1821));
        save(new Author("Михаил", "Булгаков", 1891));
    }
}
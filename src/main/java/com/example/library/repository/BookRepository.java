package com.example.library.repository;

import com.example.library.model.Book;
import org.springframework.stereotype.Repository;

@Repository
public class BookRepository extends MapRepository<Book> {
    // Так как здесь требуются заполненные авторы и библиотеки, заполнять буду
    // в сервисе при инициализации. Пока будет пусто.
}
package com.example.library.repository;

import com.example.library.model.Library;
import org.springframework.stereotype.Repository;

@Repository
public class LibraryRepository extends MapRepository<Library> {
    public LibraryRepository() {
        save(new Library("Центральная", "ул. Ленина, 1"));
        save(new Library("Научная", "ул. Мира, 15"));
    }
}
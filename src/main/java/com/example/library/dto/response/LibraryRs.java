package com.example.library.dto.response;

import com.example.library.model.Library;

import java.util.List;
import java.util.stream.StreamSupport;

public record LibraryRs(Long id, String name, String address) {
    public static LibraryRs from(Library library) {
        return new LibraryRs(library.getId(), library.getName(), library.getAddress());
    }
    public static List<LibraryRs> fromList(Iterable<Library> entities) {
        return StreamSupport.stream(entities.spliterator(), false).map(LibraryRs::from).toList();
    }
}
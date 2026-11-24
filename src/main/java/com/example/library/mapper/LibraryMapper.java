package com.example.library.mapper;

import com.example.library.dto.request.LibraryRq;
import com.example.library.dto.response.LibraryRs;
import com.example.library.model.Library;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class LibraryMapper implements CommonMapper<Library, LibraryRq, LibraryRs> {
    @Override
    public Library toEntity(LibraryRq rq) {
        return new Library(rq.getName(), rq.getAddress());
    }

    @Override
    public LibraryRs toRs(Library entity) {
        LibraryRs rs = new LibraryRs();
        rs.setId(entity.getId());
        rs.setName(entity.getName());
        rs.setAddress(entity.getAddress());
        return rs;
    }

    @Override
    public List<LibraryRs> toRsList(List<Library> entities) {
        return entities.stream().map(this::toRs).collect(Collectors.toList());
    }
}
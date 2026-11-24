package com.example.library.mapper;

import com.example.library.dto.request.AuthorRq;
import com.example.library.dto.response.AuthorRs;
import com.example.library.model.Author;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AuthorMapper implements CommonMapper<Author, AuthorRq, AuthorRs> {
    @Override
    public Author toEntity(AuthorRq rq) {
        return new Author(rq.getFirstName(), rq.getLastName(), rq.getBirthYear());
    }

    @Override
    public AuthorRs toRs(Author entity) {
        AuthorRs rs = new AuthorRs();
        rs.setId(entity.getId());
        rs.setFirstName(entity.getFirstName());
        rs.setLastName(entity.getLastName());
        rs.setBirthYear(entity.getBirthYear());
        return rs;
    }

    @Override
    public List<AuthorRs> toRsList(List<Author> entities) {
        return entities.stream().map(this::toRs).collect(Collectors.toList());
    }
}
package com.example.library.service;

import com.example.library.dto.request.AuthorRq;
import com.example.library.dto.response.AuthorRs;
import com.example.library.mapper.AuthorMapper;
import com.example.library.model.Author;
import com.example.library.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    private final AuthorRepository repository;
    private final AuthorMapper mapper;

    public AuthorService(AuthorRepository repository, AuthorMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<AuthorRs> findAll() {
        return mapper.toRsList(repository.findAll());
    }

    public AuthorRs findById(Long id) {
        Author author = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Автор не найден!!!"));
        return mapper.toRs(author);
    }

    public AuthorRs create(AuthorRq rq) {
        Author author = mapper.toEntity(rq);
        return mapper.toRs(repository.save(author));
    }

    public AuthorRs update(Long id, AuthorRq rq) {
        Author author = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Автор не найден!!!"));
        author.setFirstName(rq.getFirstName());
        author.setLastName(rq.getLastName());
        author.setBirthYear(rq.getBirthYear());
        return mapper.toRs(repository.save(author));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Автор не найден!!!");
        }
        repository.deleteById(id);
    }
}
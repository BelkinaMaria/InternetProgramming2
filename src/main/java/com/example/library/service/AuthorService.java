package com.example.library.service;

import com.example.library.api.PageRs;
import com.example.library.dto.request.AuthorRq;
import com.example.library.dto.response.AuthorRs;
import com.example.library.model.Author;
import com.example.library.repository.AuthorRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class AuthorService {
    private final AuthorRepository repository;

    public AuthorService(AuthorRepository repository) {
        this.repository = repository;
    }

    public List<AuthorRs> getAll() {
        return AuthorRs.fromList(repository.findAll());
    }

    public PageRs<AuthorRs> getAll(Pageable pageable) {
        return PageRs.from(repository.findAll(pageable), AuthorRs::from);
    }

    public AuthorRs get(Long id) {
        Author author = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Автор не найден!!!"));
        return AuthorRs.from(author);
    }

    public AuthorRs create(AuthorRq rq) {
        Author author = new Author(rq.firstName(), rq.lastName(), rq.birthYear());
        return AuthorRs.from(repository.save(author));
    }

    public AuthorRs update(Long id, AuthorRq rq) {
        Author author = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Автор не найден!!!"));
        author.setFirstName(rq.firstName());
        author.setLastName(rq.lastName());
        author.setBirthYear(rq.birthYear());
        return AuthorRs.from(repository.save(author));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Автор не найден!!!");
        }
        repository.deleteById(id);
    }
}
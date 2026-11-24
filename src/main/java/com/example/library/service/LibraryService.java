package com.example.library.service;

import com.example.library.dto.request.LibraryRq;
import com.example.library.dto.response.LibraryRs;
import com.example.library.mapper.LibraryMapper;
import com.example.library.model.Library;
import com.example.library.repository.LibraryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {
    private final LibraryRepository repository;
    private final LibraryMapper mapper;

    public LibraryService(LibraryRepository repository, LibraryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<LibraryRs> findAll() {
        return mapper.toRsList(repository.findAll());
    }

    public LibraryRs findById(Long id) {
        Library library = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Библиотека не найдена!!!"));
        return mapper.toRs(library);
    }

    public LibraryRs create(LibraryRq rq) {
        Library library = mapper.toEntity(rq);
        return mapper.toRs(repository.save(library));
    }

    public LibraryRs update(Long id, LibraryRq rq) {
        Library library = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Библиотека не найдена!!!"));
        library.setName(rq.getName());
        library.setAddress(rq.getAddress());
        return mapper.toRs(repository.save(library));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Библиотека не найдена!!!");
        }
        repository.deleteById(id);
    }
}
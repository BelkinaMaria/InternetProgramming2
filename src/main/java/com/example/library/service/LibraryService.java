package com.example.library.service;

import com.example.library.api.PageRs;
import com.example.library.dto.request.LibraryRq;
import com.example.library.dto.response.LibraryRs;
import com.example.library.model.Library;
import com.example.library.repository.LibraryRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class LibraryService {
    private final LibraryRepository repository;

    public LibraryService(LibraryRepository repository) {
        this.repository = repository;
    }

    public List<LibraryRs> getAll() {
        return LibraryRs.fromList(repository.findAll());
    }

    public PageRs<LibraryRs> getAll(Pageable pageable) {
        return PageRs.from(repository.findAll(pageable), LibraryRs::from);
    }

    public LibraryRs get(Long id) {
        Library library = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Библиотека не найдена!!!"));
        return LibraryRs.from(library);
    }

    public LibraryRs create(LibraryRq rq) {
        Library library = new Library(rq.name(), rq.address());
        return LibraryRs.from(repository.save(library));
    }

    public LibraryRs update(Long id, LibraryRq rq) {
        Library library = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Библиотека не найдена!!!"));
        library.setName(rq.name());
        library.setAddress(rq.address());
        return LibraryRs.from(repository.save(library));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Библиотека не найдена!!!");
        }
        repository.deleteById(id);
    }
}
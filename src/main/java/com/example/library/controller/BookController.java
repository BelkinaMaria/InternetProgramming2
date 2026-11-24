package com.example.library.controller;

import com.example.library.dto.request.BookRq;
import com.example.library.dto.response.BookRs;
import com.example.library.dto.response.LibraryStatsRs;
import com.example.library.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Книги", description = "Управление книгами.")
public class BookController {
    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Получить все книги.")
    public List<BookRs> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить книгу по id.")
    public BookRs getById(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    @Operation(summary = "Создать книгу.")
    public ResponseEntity<BookRs> create(@Valid @RequestBody BookRq rq) {
        return new ResponseEntity<>(service.create(rq), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить книгу.")
    public BookRs update(@PathVariable Long id, @Valid @RequestBody BookRq rq) {
        return service.update(id, rq);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить книгу.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/stats")
    @Operation(summary = "Получить статистику по библиотекам.")
    public List<LibraryStatsRs> getStats() {
        return service.getStatistics();
    }
}
package com.example.library.controller;

import com.example.library.dto.request.AuthorRq;
import com.example.library.dto.response.AuthorRs;
import com.example.library.service.AuthorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@Tag(name = "Авторы", description = "Управление авторами.")
public class AuthorController {
    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Получить всех авторов.")
    public List<AuthorRs> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить автора по id.")
    public AuthorRs getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Создать автора.")
    public ResponseEntity<AuthorRs> create(@Valid @RequestBody AuthorRq rq) {
        return new ResponseEntity<>(service.create(rq), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить автора.")
    public AuthorRs update(@PathVariable Long id, @Valid @RequestBody AuthorRq rq) {
        return service.update(id, rq);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить автора.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
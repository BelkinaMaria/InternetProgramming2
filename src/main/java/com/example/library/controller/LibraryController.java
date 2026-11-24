package com.example.library.controller;

import com.example.library.api.PageHelper;
import com.example.library.api.PageRs;
import com.example.library.dto.request.LibraryRq;
import com.example.library.dto.response.LibraryRs;
import com.example.library.service.LibraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/libraries")
@Tag(name = "Библиотеки", description = "Управление библиотеками.")
public class LibraryController {
    private final LibraryService service;

    public LibraryController(LibraryService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Получить все библиотеки с пагинацией.")
    public PageRs<LibraryRs> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int size) {
        return service.getAll(PageHelper.toPageable(page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить библиотеку по id.")
    public LibraryRs getById(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    @Operation(summary = "Создать библиотеку.")
    public ResponseEntity<LibraryRs> create(@Valid @RequestBody LibraryRq rq) {
        return new ResponseEntity<>(service.create(rq), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить библиотеку.")
    public LibraryRs update(@PathVariable Long id, @Valid @RequestBody LibraryRq rq) {
        return service.update(id, rq);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить библиотеку.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
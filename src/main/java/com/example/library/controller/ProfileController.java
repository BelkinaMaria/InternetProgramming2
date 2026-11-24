package com.example.library.controller;

import com.example.library.api.PageHelper;
import com.example.library.api.PageRs;
import com.example.library.dto.request.ProfileRq;
import com.example.library.dto.response.ProfileRs;
import com.example.library.service.ProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@Tag(name = "Профиль", description = "Управление профилем пользователя.")
public class ProfileController {
    private final ProfileService service;

    public ProfileController(ProfileService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Получить все профили с пагинацией.")
    public PageRs<ProfileRs> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int size) {
        return service.getAll(PageHelper.toPageable(page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить профиль по id.")
    public ProfileRs getById(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    @Operation(summary = "Создать профиль.")
    public ResponseEntity<ProfileRs> create(@Valid @RequestBody ProfileRq rq) {
        return new ResponseEntity<>(service.create(rq), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить профиль.")
    public ProfileRs update(@PathVariable Long id, @Valid @RequestBody ProfileRq rq) {
        return service.update(id, rq);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить профиль.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
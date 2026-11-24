package com.example.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRq(
        @NotBlank String title,
        @NotNull Integer year,
        @NotNull Long authorId,
        @NotNull Long libraryId) {}
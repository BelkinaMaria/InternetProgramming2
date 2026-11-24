package com.example.library.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AuthorRq(@NotBlank String firstName, @NotBlank String lastName, Integer birthYear) {}
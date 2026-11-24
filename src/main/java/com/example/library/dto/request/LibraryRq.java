package com.example.library.dto.request;

import jakarta.validation.constraints.NotBlank;

public record LibraryRq(@NotBlank String name, @NotBlank String address) {}
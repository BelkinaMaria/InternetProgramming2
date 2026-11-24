package com.example.library.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record ProfileRq(
        @NotBlank String name,
        @NotBlank @Email String email,
        List<Long> borrowedBookIds) {}
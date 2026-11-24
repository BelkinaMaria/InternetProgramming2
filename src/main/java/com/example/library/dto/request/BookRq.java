package com.example.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookRq {
    @NotBlank(message = "Название книги обязательно!!!")
    private String title;
    @NotNull(message = "Год обязателен!!!")
    private Integer year;
    @NotNull(message = "ID автора обязателен!!!")
    private Long authorId;
    @NotNull(message = "ID библиотеки обязателен!!!")
    private Long libraryId;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public Long getLibraryId() { return libraryId; }
    public void setLibraryId(Long libraryId) { this.libraryId = libraryId; }
}
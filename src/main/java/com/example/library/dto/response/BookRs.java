package com.example.library.dto.response;

public class BookRs {
    private Long id;
    private String title;
    private Integer year;
    private AuthorRs author;
    private LibraryRs library;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public AuthorRs getAuthor() { return author; }
    public void setAuthor(AuthorRs author) { this.author = author; }
    public LibraryRs getLibrary() { return library; }
    public void setLibrary(LibraryRs library) { this.library = library; }
}
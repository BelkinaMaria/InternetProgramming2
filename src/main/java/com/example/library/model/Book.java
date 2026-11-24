package com.example.library.model;

public class Book extends BaseEntity {
    private String title;
    private Integer year;
    private Author author;
    private Library library;

    public Book() {}

    public Book(String title, Integer year, Author author, Library library) {
        this.title = title;
        this.year = year;
        this.author = author;
        this.library = library;
    }

    // Геттеры-сеттеры.
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
    public Library getLibrary() { return library; }
    public void setLibrary(Library library) { this.library = library; }
}
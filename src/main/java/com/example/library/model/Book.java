package com.example.library.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(name = "publish_year")
    private Integer year;

    // Связь с автором.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    // Связь с библиотекой.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "library_id")
    private Library library;

    // Связь с профилем.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id")
    private Profile profile;

    public Book() {}
    public Book(String title, Integer year, Author author, Library library) {
        this.title = title;
        this.year = year;
        this.author = author;
        this.library = library;
    }

    // Геттеры-сеттеры.
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
    public Library getLibrary() { return library; }
    public void setLibrary(Library library) { this.library = library; }
    public Profile getProfile() { return profile; }
    public void setProfile(Profile profile) { this.profile = profile; }
}
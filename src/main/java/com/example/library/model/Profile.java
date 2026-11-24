package com.example.library.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "profiles")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    // Профиль-книги.
    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
    private List<Book> borrowedBooks = new ArrayList<>();

    public Profile() {}

    public Profile(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }
    public void setBorrowedBooks(List<Book> borrowedBooks) { this.borrowedBooks = borrowedBooks; }

    public void addBook(Book book) {
        borrowedBooks.add(book);
        book.setProfile(this);
    }
    public void removeBook(Book book) {
        borrowedBooks.remove(book);
        book.setProfile(null);
    }
}
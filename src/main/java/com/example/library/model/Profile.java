package com.example.library.model;

import java.util.ArrayList;
import java.util.List;

public class Profile extends BaseEntity {
    private String name;
    private String email;
    private List<Book> borrowedBooks = new ArrayList<>();

    public Profile() {}

    public Profile(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Геттеры-сеттеры.
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }
    public void setBorrowedBooks(List<Book> borrowedBooks) { this.borrowedBooks = borrowedBooks; }
}
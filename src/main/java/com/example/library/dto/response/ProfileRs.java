package com.example.library.dto.response;

import java.util.List;

public class ProfileRs {
    private Long id;
    private String name;
    private String email;
    private List<BookRs> borrowedBooks;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<BookRs> getBorrowedBooks() { return borrowedBooks; }
    public void setBorrowedBooks(List<BookRs> borrowedBooks) { this.borrowedBooks = borrowedBooks; }
}
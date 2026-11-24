package com.example.library.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class ProfileRq {
    @NotBlank(message = "Имя обязательно!!!")
    private String name;
    @NotBlank(message = "Email обязателен!!!")
    @Email(message = "Некорректный формат email!!!")
    private String email;
    private List<Long> borrowedBookIds;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Long> getBorrowedBookIds() { return borrowedBookIds; }
    public void setBorrowedBookIds(List<Long> borrowedBookIds) { this.borrowedBookIds = borrowedBookIds; }
}
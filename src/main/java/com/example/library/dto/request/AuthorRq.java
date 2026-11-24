package com.example.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AuthorRq {
    @NotBlank(message = "Имя не может быть пустым!!!")
    private String firstName;

    @NotBlank(message = "Фамилия не может быть пустой!!!")
    private String lastName;

    @NotNull(message = "Год рождения обязателен!!!")
    private Integer birthYear;

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public Integer getBirthYear() { return birthYear; }
    public void setBirthYear(Integer birthYear) { this.birthYear = birthYear; }
}
package com.example.library.dto.request;

import jakarta.validation.constraints.NotBlank;

public class LibraryRq {
    @NotBlank(message = "Название библиотеки обязательно!!!")
    private String name;
    @NotBlank(message = "Адрес обязателен!!!")
    private String address;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
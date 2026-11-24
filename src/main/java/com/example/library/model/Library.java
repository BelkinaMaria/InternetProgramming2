package com.example.library.model;

public class Library extends BaseEntity {
    private String name;
    private String address;

    public Library() {}

    public Library(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Геттеры-сеттеры.
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
package com.example.library.model;

/**
 * Базовый класс для всех сущностей.
 */
public abstract class BaseEntity {
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}

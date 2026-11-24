package com.example.library.repository;

import com.example.library.model.BaseEntity;

import java.util.List;
import java.util.Optional;

public interface CommonRepository<T extends BaseEntity> {
    T save(T entity);
    Optional<T> findById(Long id);
    List<T> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}
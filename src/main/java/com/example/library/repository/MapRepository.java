package com.example.library.repository;

import com.example.library.model.BaseEntity;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Базовый класс репозитория.
 */
public abstract class MapRepository<T extends BaseEntity> implements CommonRepository<T> {
    protected final Map<Long, T> storage = new HashMap<>();
    protected final AtomicLong idCounter = new AtomicLong(0);

    @Override
    public T save(T entity) {
        if (entity.getId() == null) {
            entity.setId(idCounter.incrementAndGet());
        }
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }
}
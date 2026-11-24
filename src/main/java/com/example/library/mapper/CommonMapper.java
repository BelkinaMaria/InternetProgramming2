package com.example.library.mapper;

import java.util.List;

public interface CommonMapper<E, Rq, Rs> {
    E toEntity(Rq rq);
    Rs toRs(E entity);
    List<Rs> toRsList(List<E> entities);
}
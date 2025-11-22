package com.example.Requerimiento.mapper.base;
import java.util.List;

public interface BaseMapper<E, D> {

    E toEntity(D dto);

    D toDTO(E entity);

    List<D> toDTOList(List<E> entities);
}


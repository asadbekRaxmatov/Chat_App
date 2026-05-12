package com.example.ChatApp.service.mapper;

import java.util.List;

public interface EntityMapper<REQ, RES, E> {

    E toEntity(REQ request);

    RES toDTO(E entity);

    List<RES> toDTO(List<E> entities);

    void partialUpdate(E entity, REQ request);
}

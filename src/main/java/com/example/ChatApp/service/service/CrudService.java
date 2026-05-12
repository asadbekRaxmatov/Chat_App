package com.example.ChatApp.service.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface CrudService<REQ, RES> {

    RES create(REQ request);

    Optional<RES> update(UUID id, REQ request);

    Optional<RES> partialUpdate(UUID id, REQ request);

    Page<RES> findAll(Pageable pageable);

    Optional<RES> findOne(UUID id);

    void delete(UUID id);
}
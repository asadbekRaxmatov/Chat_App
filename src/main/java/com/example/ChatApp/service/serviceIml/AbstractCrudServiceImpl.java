package com.example.ChatApp.service.serviceIml;

import com.example.ChatApp.service.mapper.EntityMapper;
import com.example.ChatApp.service.service.CrudService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Transactional
public abstract class AbstractCrudServiceImpl<E, REQ, RES>
        implements CrudService<REQ, RES> {

    protected final JpaRepository<E, Long> repository;
    protected final EntityMapper<REQ, RES, E> mapper;

    protected AbstractCrudServiceImpl(
            JpaRepository<E, Long> repository,
            EntityMapper<REQ, RES, E> mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    protected abstract Optional<E> findByPublicId(UUID publicId);

    @Override
    public RES create(REQ request) {
        E entity = mapper.toEntity(request);
        entity = repository.save(entity);
        return mapper.toDTO(entity);
    }

    @Override
    public Optional<RES> update(UUID id, REQ request) {
        return findByPublicId(id)
                .map(entity -> {
                    mapper.partialUpdate(entity, request);
                    return repository.save(entity);
                })
                .map(mapper::toDTO);
    }

    @Override
    public Optional<RES> partialUpdate(UUID id, REQ request) {
        return update(id, request);
    }

    @Override
    public Page<RES> findAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toDTO);
    }

    @Override
    public Optional<RES> findOne(UUID id) {
        return findByPublicId(id)
                .map(mapper::toDTO);
    }

    @Override
    public void delete(UUID id) {
        findByPublicId(id)
                .ifPresent(repository::delete);
    }
}

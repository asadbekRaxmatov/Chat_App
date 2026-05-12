package com.example.ChatApp.service.serviceIml;

import com.example.ChatApp.domain.IdempotencyKey;
import com.example.ChatApp.repository.IdempotencyRepository;
import com.example.ChatApp.service.service.IdempotencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IdempotencyServiceImpl
        implements IdempotencyService {

    private final IdempotencyRepository repository;

    @Override
    public boolean exists(String key) {
        return repository.findByIdempotencyKey(key)
                .isPresent();
    }

    @Override
    public void save(String key, String response) {

        IdempotencyKey entity =
                new IdempotencyKey();

        entity.setIdempotencyKey(key);
        entity.setResponse(response);

        repository.save(entity);
    }
}

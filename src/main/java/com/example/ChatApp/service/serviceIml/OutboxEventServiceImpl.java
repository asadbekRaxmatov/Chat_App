package com.example.ChatApp.service.serviceIml;

import com.example.ChatApp.domain.OutboxEvent;
import com.example.ChatApp.domain.OutboxStatus;
import com.example.ChatApp.repository.OutboxEventRepository;
import com.example.ChatApp.service.service.OutboxEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OutboxEventServiceImpl
        implements OutboxEventService {

    private final OutboxEventRepository repository;

    @Override
    public void saveEvent(
            String aggregateType,
            UUID aggregateId,
            String eventType,
            String payload
    ) {

        OutboxEvent event = new OutboxEvent();


        event.setAggregateType(aggregateType);
        event.setAggregateId(aggregateId);
        event.setEventType(eventType);
        event.setPayload(payload);
        event.setStatus(OutboxStatus.NEW);

        repository.save(event);
    }
}

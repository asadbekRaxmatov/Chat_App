package com.example.ChatApp.service.service;

import java.util.UUID;

public interface OutboxEventService {

    void saveEvent(
            String aggregateType,
            UUID aggregateId,
            String eventType,
            String payload
    );
}

package com.example.consumer;

import com.example.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageCreatedConsumer {

    private final NotificationService service;

    @KafkaListener(
            topics = "message-created-topic",
            groupId = "notification-group"
    )
    public void consume(String payload) {

        service.sendNotification(payload);
    }
}

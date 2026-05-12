package com.example.handler;

import com.example.service.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationHandler {

    private final NotificationService notificationService;

    @KafkaListener(topics = "message-created-topic", groupId = "notification-group")
    public void handle(String message) {

        String[] parts = message.split("\\|");

        String messageId = parts[0];
        String chatId = parts[1];
        String authorId = parts[2];
        String content = parts[3];

        notificationService.send(messageId, chatId, authorId, content);
    }


}

package com.example.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendNotification(String payload) {

        System.out.println(
                "NEW MESSAGE NOTIFICATION = " + payload
        );
    }

    public void send(String messageId, String chatId, String authorId, String content) {

        System.out.println("New message from " + authorId);
    }
}

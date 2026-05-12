package com.example.ChatApp.service.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageCreatedEventDTO {

    private UUID messageId;

    private UUID chatId;

    private UUID senderId;

    private UUID receiverId;

    private String content;
}

package com.example.ChatApp.service.dto.request;

import com.example.ChatApp.domain.MessageType;
import lombok.Data;

import java.util.UUID;

@Data
public class MessageCreateDTO {

    private UUID chatId;

    private UUID authorId;

    private MessageType contentType;

    private String content;
}
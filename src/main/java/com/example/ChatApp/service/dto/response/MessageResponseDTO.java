package com.example.ChatApp.service.dto.response;

import com.example.ChatApp.domain.MessageType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageResponseDTO {

    private UUID publicId;

    private UUID chatId;

    private UUID authorId;

    private MessageType contentType;

    private String content;

    private Instant createdAt;
}

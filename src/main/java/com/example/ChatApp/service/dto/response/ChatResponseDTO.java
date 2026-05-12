package com.example.ChatApp.service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatResponseDTO {

    private UUID publicId;

    private String chatName;

    private Instant createdAt;
}

package com.example.ChatApp.service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.Set;
import java.util.UUID;

@Data
public class ChatCreateDTO {
    @NotBlank
    private String chatName;

    @NotEmpty
    private Set<UUID> userIds;
}

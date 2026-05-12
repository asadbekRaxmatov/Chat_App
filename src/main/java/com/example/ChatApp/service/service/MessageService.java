package com.example.ChatApp.service.service;

import com.example.ChatApp.service.dto.request.MessageCreateDTO;
import com.example.ChatApp.service.dto.response.MessageResponseDTO;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;
import java.util.UUID;

public interface MessageService
        extends CrudService<MessageCreateDTO, MessageResponseDTO> {

    List<MessageResponseDTO> getByChat(UUID chatId, Jwt jwt);

    MessageResponseDTO create(MessageCreateDTO dto, String idempotencyKey);
}
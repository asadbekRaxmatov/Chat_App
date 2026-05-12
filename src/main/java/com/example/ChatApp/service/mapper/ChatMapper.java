package com.example.ChatApp.service.mapper;

import com.example.ChatApp.domain.Chat;
import com.example.ChatApp.service.dto.request.ChatCreateDTO;
import com.example.ChatApp.service.dto.response.ChatResponseDTO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ChatMapper implements EntityMapper<ChatCreateDTO, ChatResponseDTO, Chat> {

    @Override
    public Chat toEntity(ChatCreateDTO dto) {
        Chat chat = new Chat();
        chat.setChatName(dto.getChatName());
        return chat;
    }

    @Override
    public ChatResponseDTO toDTO(Chat chat) {
        return new ChatResponseDTO(
                chat.getPublicId(),
                chat.getChatName(),
                chat.getCreatedAt()
        );
    }

    @Override
    public List<ChatResponseDTO> toDTO(List<Chat> entities) {
        return entities.stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public void partialUpdate(Chat entity, ChatCreateDTO dto) {

        if (dto.getChatName() != null) {
            entity.setChatName(dto.getChatName());
        }
    }
}

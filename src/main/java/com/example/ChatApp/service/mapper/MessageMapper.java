package com.example.ChatApp.service.mapper;

import com.example.ChatApp.domain.Message;
import com.example.ChatApp.service.dto.request.MessageCreateDTO;
import com.example.ChatApp.service.dto.response.MessageResponseDTO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MessageMapper implements EntityMapper<MessageCreateDTO, MessageResponseDTO, Message> {

    @Override
    public Message toEntity(MessageCreateDTO dto) {
        Message message = new Message();
        message.setContent(dto.getContent());
        message.setContentType(dto.getContentType());
        return message;
    }

    @Override
    public MessageResponseDTO toDTO(Message message) {
        return new MessageResponseDTO(
                message.getPublicId(),
                message.getChat().getPublicId(),
                message.getAuthor().getPublicId(),
                message.getContentType(),
                message.getContent(),
                message.getCreatedAt()
        );
    }

    @Override
    public List<MessageResponseDTO> toDTO(List<Message> entities) {
        return entities.stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public void partialUpdate(Message entity, MessageCreateDTO dto) {

        if (dto.getContent() != null) {
            entity.setContent(dto.getContent());
        }

        if (dto.getContentType() != null) {
            entity.setContentType(dto.getContentType());
        }

    }
}

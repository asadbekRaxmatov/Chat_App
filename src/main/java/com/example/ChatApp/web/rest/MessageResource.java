package com.example.ChatApp.web.rest;

import com.example.ChatApp.service.dto.request.MessageCreateDTO;
import com.example.ChatApp.service.dto.response.MessageResponseDTO;
import com.example.ChatApp.service.service.MessageService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;


@Tag(name = "Message", description = "Message CRUD APIs")
@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageResource {
    private final MessageService messageService;

    @PostMapping
    public MessageResponseDTO send(@RequestBody MessageCreateDTO dto,
                                   @RequestHeader("Idempotency-Key") String key) {

        return messageService.create(dto, key);
    }

    @GetMapping("/{id}")
    public Optional<MessageResponseDTO> get(@PathVariable UUID id) {
        return messageService.findOne(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        messageService.delete(id);
    }

    @PostMapping("/chat")
    public List<MessageResponseDTO> getByChat(@RequestParam UUID chatId, @AuthenticationPrincipal Jwt jwt) {
        return messageService.getByChat(chatId, jwt);
    }
}
package com.example.ChatApp.web.rest;


import com.example.ChatApp.service.dto.request.ChatCreateDTO;
import com.example.ChatApp.service.dto.response.ChatResponseDTO;
import com.example.ChatApp.service.service.ChatService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Tag(name = "Chat", description = "Chat CRUD APIs")
@RestController
@RequestMapping("/chats")
@RequiredArgsConstructor
public class ChatResource {
    private final ChatService chatService;

    @PostMapping
    public ChatResponseDTO create(@RequestBody ChatCreateDTO dto) {
        return chatService.create(dto);
    }

    @GetMapping("/{id}")
    public Optional<ChatResponseDTO> get(@PathVariable UUID id) {
        return chatService.findOne(id);
    }

    @PutMapping("/{id}")
    public Optional<ChatResponseDTO> update(@PathVariable UUID id,
                                            @RequestBody ChatCreateDTO dto) {
        return chatService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        chatService.delete(id);
    }


    //current user chats
    @PostMapping("/user")
    public List<ChatResponseDTO> getUserChats(@AuthenticationPrincipal Jwt jwt) {
        return chatService.getUserChats(jwt);
    }
}

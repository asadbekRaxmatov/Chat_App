package com.example.ChatApp.service.service;

import com.example.ChatApp.service.dto.request.ChatCreateDTO;
import com.example.ChatApp.service.dto.response.ChatResponseDTO;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;


public interface ChatService
        extends CrudService<ChatCreateDTO, ChatResponseDTO> {

    List<ChatResponseDTO> getUserChats(Jwt jwt);



}

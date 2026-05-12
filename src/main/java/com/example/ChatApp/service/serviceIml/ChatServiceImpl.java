package com.example.ChatApp.service.serviceIml;

import com.example.ChatApp.domain.Chat;
import com.example.ChatApp.domain.User;
import com.example.ChatApp.repository.ChatRepository;
import com.example.ChatApp.repository.UserRepository;
import com.example.ChatApp.security.AuthService;
import com.example.ChatApp.service.dto.request.ChatCreateDTO;
import com.example.ChatApp.service.dto.response.ChatResponseDTO;
import com.example.ChatApp.service.mapper.ChatMapper;
import com.example.ChatApp.service.service.ChatService;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class ChatServiceImpl
        extends AbstractCrudServiceImpl<Chat, ChatCreateDTO, ChatResponseDTO>
        implements ChatService {

    private final ChatRepository chatRepository;
    private final UserRepository userRepository;
    private final ChatMapper chatMapper;
    private final AuthService authService;

    public ChatServiceImpl(ChatRepository chatRepository,
                           ChatMapper chatMapper,
                           UserRepository userRepository,
                           AuthService authService) {
        super(chatRepository, chatMapper);
        this.chatRepository = chatRepository;
        this.chatMapper = chatMapper;
        this.userRepository = userRepository;
        this.authService = authService;
    }

    @Override
    protected Optional<Chat> findByPublicId(UUID publicId) {
        return chatRepository.findByPublicId(publicId);
    }

    @Override
    public ChatResponseDTO create(ChatCreateDTO dto) {

        Set<User> users = dto.getUserIds().stream()
                .map(id -> userRepository.findByPublicId(id)
                        .orElseThrow(() -> new RuntimeException("User not found")))
                .collect(Collectors.toSet());

        Chat chat = new Chat();
        chat.setChatName(dto.getChatName());
        chat.setUsers(users);

        chat = chatRepository.save(chat);

        return chatMapper.toDTO(chat);
    }

    @Override
    public List<ChatResponseDTO> getUserChats(Jwt jwt) {

        User userId = authService.getCurrentUser(jwt);

        userRepository.findByPublicId(userId.getPublicId())
                .orElseThrow(() -> new RuntimeException("User not found"));


        return chatRepository.findByUserChats(userId.getPublicId())
                .stream()
                .map(chatMapper::toDTO)
                .toList();
    }
}
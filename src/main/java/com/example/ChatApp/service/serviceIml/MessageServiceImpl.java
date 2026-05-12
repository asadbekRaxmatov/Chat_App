package com.example.ChatApp.service.serviceIml;

import com.example.ChatApp.domain.Chat;
import com.example.ChatApp.domain.IdempotencyKey;
import com.example.ChatApp.domain.Message;
import com.example.ChatApp.domain.User;
import com.example.ChatApp.repository.ChatRepository;
import com.example.ChatApp.repository.IdempotencyRepository;
import com.example.ChatApp.repository.MessageRepository;
import com.example.ChatApp.repository.UserRepository;
import com.example.ChatApp.security.AuthService;
import com.example.ChatApp.service.dto.request.MessageCreateDTO;
import com.example.ChatApp.service.dto.response.MessageResponseDTO;
import com.example.ChatApp.service.mapper.MessageMapper;
import com.example.ChatApp.service.service.MessageService;
import com.example.ChatApp.service.service.OutboxEventService;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class MessageServiceImpl
        extends AbstractCrudServiceImpl<Message, MessageCreateDTO, MessageResponseDTO>
        implements MessageService {

    private final MessageRepository messageRepository;
    private final ChatRepository chatRepository;
    private final UserRepository userRepository;
    private final MessageMapper messageMapper;
    private final AuthService authService;
    private final OutboxEventService outboxEventService;
    private final IdempotencyRepository idempotencyRepository;

    public MessageServiceImpl(MessageRepository messageRepository,
                              MessageMapper messageMapper,
                              ChatRepository chatRepository,
                              UserRepository userRepository,
                              AuthService authService,
                              OutboxEventService outboxEventService,
                              IdempotencyRepository idempotencyRepository) {
        super(messageRepository, messageMapper);
        this.messageRepository = messageRepository;
        this.messageMapper = messageMapper;
        this.chatRepository = chatRepository;
        this.userRepository = userRepository;
        this.authService = authService;
        this.outboxEventService = outboxEventService;
        this.idempotencyRepository = idempotencyRepository;
    }

    @Override
    protected Optional<Message> findByPublicId(UUID publicId) {
        return messageRepository.findByPublicId(publicId);
    }

    @Override
    public MessageResponseDTO create(MessageCreateDTO dto, String key) {

        Optional<IdempotencyKey> existing =
                idempotencyRepository.findByIdempotencyKey(key);

        if (existing.isPresent()) {
            throw new RuntimeException("Duplicate request. Already processed.");
        }

        Chat chat = chatRepository.findByPublicId(dto.getChatId())
                .orElseThrow(() -> new RuntimeException("Chat not found"));

        User author = userRepository.findByPublicId(dto.getAuthorId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!chat.getUsers().contains(author)) {
            throw new RuntimeException("User not in chat");
        }

        Message message = messageMapper.toEntity(dto);
        message.setChat(chat);
        message.setAuthor(author);

        message = messageRepository.save(message);

        chat.setLastMessage(message);
        chatRepository.save(chat);

        String payload =
                message.getPublicId() + "|" +
                        chat.getPublicId() + "|" +
                        author.getPublicId() + "|" +
                        message.getContent();

        outboxEventService.saveEvent(
                "MESSAGE",
                message.getPublicId(),
                "MESSAGE_CREATED",
                payload
        );

        MessageResponseDTO response = messageMapper.toDTO(message);

        String response1 =
                "{\"messageId\":\"" + message.getPublicId() + "\"," +
                        "\"chatId\":\"" + chat.getPublicId() + "\"}";

        idempotencyRepository.save(
                IdempotencyKey.builder()
                        .idempotencyKey(key)
                        .response(response1)
                        .createdAt(Instant.now())
                        .build()
        );

        return response;
    }

    @Override
    public List<MessageResponseDTO> getByChat(UUID chatId, Jwt auth) {

        User user = authService.getCurrentUser(auth);

        if (!chatRepository.isUserInChat(user.getPublicId(), chatId)) {
            throw new RuntimeException("Access denied");
        }

        return messageRepository.findByChat(chatId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

}
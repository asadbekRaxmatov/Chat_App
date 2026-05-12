package com.example.ChatApp.service.serviceIml;

import com.example.ChatApp.domain.User;
import com.example.ChatApp.repository.UserRepository;
import com.example.ChatApp.service.dto.request.UserCreateDTO;
import com.example.ChatApp.service.dto.response.UserResponseDTO;
import com.example.ChatApp.service.mapper.UserMapper;
import com.example.ChatApp.service.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class UserServiceImpl
        extends AbstractCrudServiceImpl<User, UserCreateDTO, UserResponseDTO>
        implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository repository, UserMapper mapper) {
        super(repository, mapper);
        this.userRepository = repository;
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    protected Optional<User> findByPublicId(UUID publicId) {
        return userRepository.findByPublicId(publicId);
    }
}
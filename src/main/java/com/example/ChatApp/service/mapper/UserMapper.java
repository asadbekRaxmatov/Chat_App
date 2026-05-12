package com.example.ChatApp.service.mapper;

import com.example.ChatApp.domain.User;
import com.example.ChatApp.service.dto.request.UserCreateDTO;
import com.example.ChatApp.service.dto.response.UserResponseDTO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper implements EntityMapper<UserCreateDTO, UserResponseDTO, User> {

    @Override
    public User toEntity(UserCreateDTO dto) {
        User user = new User();
        user.setFullName(dto.getUsername());
        return user;
    }

    @Override
    public UserResponseDTO toDTO(User user) {
        return new UserResponseDTO(
                user.getPublicId(),
                user.getFullName(),
                user.getCreatedAt()
        );
    }

    @Override
    public List<UserResponseDTO> toDTO(List<User> list) {
        return list.stream().map(this::toDTO).toList();
    }

    @Override
    public void partialUpdate(User entity, UserCreateDTO dto) {
        if (dto.getUsername() != null) {
            entity.setFullName(dto.getUsername());
        }
    }
}

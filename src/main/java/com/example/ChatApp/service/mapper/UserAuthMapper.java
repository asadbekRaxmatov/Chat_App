package com.example.ChatApp.service.mapper;


import com.example.ChatApp.domain.User;
import com.example.ChatApp.service.dto.UserAuthDTO;
import org.springframework.stereotype.Component;

@Component
public class UserAuthMapper {

    public UserAuthDTO toDto(User user) {

        UserAuthDTO dto = new UserAuthDTO();
        dto.setPublicId(user.getPublicId());
        dto.setFullName(user.getFullName());

        return dto;
    }
}

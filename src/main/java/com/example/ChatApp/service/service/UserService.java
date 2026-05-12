package com.example.ChatApp.service.service;

import com.example.ChatApp.service.dto.request.UserCreateDTO;
import com.example.ChatApp.service.dto.response.UserResponseDTO;

import java.util.List;


public interface UserService
        extends CrudService<UserCreateDTO, UserResponseDTO>{

    List<UserResponseDTO> getAllUsers();

}

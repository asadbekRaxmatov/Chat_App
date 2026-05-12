package com.example.ChatApp.web.rest;


import com.example.ChatApp.service.dto.request.UserCreateDTO;
import com.example.ChatApp.service.dto.response.UserResponseDTO;
import com.example.ChatApp.service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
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


@Tag(name = "User", description = "User CRUD APIs")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserResource {

    private final UserService service;


    @Operation(summary = "Create user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User created"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PostMapping
    public UserResponseDTO create(@RequestBody UserCreateDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public Optional<UserResponseDTO> get(@PathVariable UUID id) {
        return service.findOne(id);
    }

    @GetMapping
    public List<UserResponseDTO> getAll() {
        return service.getAllUsers();
    }

    @PutMapping("/{id}")
    public Optional<UserResponseDTO> update(@PathVariable UUID id,
                                            @RequestBody UserCreateDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

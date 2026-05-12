package com.example.ChatApp.web.rest;


import com.example.ChatApp.domain.User;
import com.example.ChatApp.security.AuthService;
import com.example.ChatApp.service.dto.UserAuthDTO;
import com.example.ChatApp.service.mapper.UserAuthMapper;
import com.example.ChatApp.service.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * Controller to authenticate users.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserAuthMapper userMapper;

    @GetMapping("/me")
    public UserAuthDTO me(@AuthenticationPrincipal Jwt jwt) {

        User user = authService.synchronizeUser(jwt);

        return userMapper.toDto(user);
    }
}

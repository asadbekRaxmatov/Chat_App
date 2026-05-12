package com.example.ChatApp.security;


import com.example.ChatApp.domain.User;
import com.example.ChatApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public User getCurrentUser(Jwt jwt) {
        return synchronizeUser(jwt);
    }

    public UUID getCurrentUserId(Jwt jwt) {
        return synchronizeUser(jwt).getPublicId();
    }

    @Transactional
    public User synchronizeUser(Jwt jwt) {

        String keycloakUserId = jwt.getSubject();

        return userRepository
                .findByKeycloakUserId(keycloakUserId)
                .orElseGet(() -> createUser(jwt));
    }

    private User createUser(Jwt jwt) {

        User user = new User();

        user.setKeycloakUserId(jwt.getSubject());

        user.setFullName(
                jwt.getClaim("preferred_username")
        );

        user.setCreatedAt(Instant.now());

        user.setPublicId(UUID.randomUUID());

        return userRepository.save(user);
    }
}

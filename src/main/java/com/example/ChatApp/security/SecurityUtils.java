package com.example.ChatApp.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Optional;
import java.util.stream.Stream;

public final class SecurityUtils {

    private SecurityUtils() {}

    //  CURRENT JWT
    public static Optional<Jwt> getCurrentJwt() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.getPrincipal() instanceof Jwt jwt) {
            return Optional.of(jwt);
        }

        return Optional.empty();
    }


    // AUTHORITIES
    public static Stream<String> getAuthorities() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) {
            return Stream.empty();
        }

        return authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority);
    }

    //  CHECK AUTHENTICATED
    public static boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        return authentication != null && authentication.isAuthenticated();
    }


    // ROLE CHECK
    public static boolean hasRole(String role) {
        return getAuthorities()
                .anyMatch(auth -> auth.equals("ROLE_" + role));
    }

    public static boolean hasAnyRole(String... roles) {
        return getAuthorities()
                .anyMatch(auth -> {
                    for (String role : roles) {
                        if (auth.equals("ROLE_" + role)) {
                            return true;
                        }
                    }
                    return false;
                });
    }
}


package com.linklite.dto;

import java.time.LocalDateTime;

// All request/response shapes live here. We never return the User entity or the password hash.
public class Records {

    public record AuthRequest(String username, String password) {}

    public record AuthResponse(String token, String username, String role) {}

    public record LinkRequest(String longUrl, LocalDateTime expiresAt) {}

    public record LinkResponse(String code, String shortUrl, String longUrl, int clickCount,
                               LocalDateTime createdAt, LocalDateTime expiresAt,
                               boolean expired, String owner) {}

    public record UserResponse(Long id, String username, String role, LocalDateTime createdAt) {}

    public record ErrorResponse(int status, String message) {}
}

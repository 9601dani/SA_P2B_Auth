package com.cinema.auth_identity.user.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.util.UUID;

@Builder(toBuilder = true)
public record UserResponseDto(
        UUID id,
        String email,
        String roleName,
        String fullName,
        boolean active
) {
}

package com.cinema.auth_identity.role.infrastructure.input.rest.dto;

import lombok.Builder;

import java.util.UUID;

@Builder(toBuilder = true)
public record RolesResponseDto(
        long id,
        String name
) {
}

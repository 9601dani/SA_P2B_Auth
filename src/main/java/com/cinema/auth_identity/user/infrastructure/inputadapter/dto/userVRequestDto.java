package com.cinema.auth_identity.user.infrastructure.inputadapter.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class userVRequestDto {
    private UUID id;

    @NotNull
    private String email;
    @NotNull
    private String password;
    @NotNull
    private String fullName;
    @NotNull
    private Long roleId;
    @NotNull
    private String roleName;

    private Boolean status;
}

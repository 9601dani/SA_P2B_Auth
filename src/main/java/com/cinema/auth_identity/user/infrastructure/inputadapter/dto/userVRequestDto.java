package com.cinema.auth_identity.user.infrastructure.inputadapter.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class userVRequestDto {
    private UUID id;
    private String email;
    private String password;
    private String fullName;
    private Long roleId;
    private String roleName;
    private Boolean status;
}

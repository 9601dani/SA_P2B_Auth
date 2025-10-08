package com.cinema.auth_identity.user.infrastructure.inputadapter.dto;

import com.cinema.auth_identity.user.application.usecase.createuser.CreateUserDto;
import jakarta.validation.constraints.NotBlank;
import lombok.Value;

@Value
public class UserRequest {

    @NotBlank
    private final String email;
    @NotBlank
    private  final String password;
    @NotBlank
    private  final String fullName;
    @NotBlank
    private  final String role;

    public CreateUserDto toDomain(){
        return new CreateUserDto(email, password, fullName, role);
    }

}

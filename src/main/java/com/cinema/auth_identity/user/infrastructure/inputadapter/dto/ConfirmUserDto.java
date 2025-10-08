package com.cinema.auth_identity.user.infrastructure.inputadapter.dto;

import com.cinema.auth_identity.user.application.usecase.confirmcode.ConfirmCodeUseDto;
import jakarta.validation.constraints.NotBlank;
import lombok.Value;

@Value
public class ConfirmUserDto{

    @NotBlank String email;
    @NotBlank String code;

    public ConfirmCodeUseDto toDomain(){
        return new ConfirmCodeUseDto(email, code);
    }
}

package com.cinema.auth_identity.user.application.usecase.confirmcode;

import com.cinema.auth_identity.user.domain.model.UserConfirm;
import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class ConfirmCodeUseDto {

    private String email;
    private String code;

    public UserConfirm toDomain(){
        return new UserConfirm(email, code);
    }
}

package com.cinema.auth_identity.user.application.usecase.authentication;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class AuthUserDto {
    String email;
    String password;
}

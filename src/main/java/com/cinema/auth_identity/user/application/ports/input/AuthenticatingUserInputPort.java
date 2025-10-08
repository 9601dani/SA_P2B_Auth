package com.cinema.auth_identity.user.application.ports.input;


import com.cinema.auth_identity.user.application.usecase.authentication.AuthUserDto;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

public interface AuthenticatingUserInputPort {
    UserEntityDomain authenticationUser(AuthUserDto authUserDto);
}

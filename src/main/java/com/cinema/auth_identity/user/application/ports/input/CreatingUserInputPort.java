package com.cinema.auth_identity.user.application.ports.input;

import com.cinema.auth_identity.user.application.usecase.createuser.CreateUserDto;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import jakarta.validation.Valid;

public interface CreatingUserInputPort {
    UserEntityDomain createUser(@Valid CreateUserDto createUserDto);
}

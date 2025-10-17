package com.cinema.auth_identity.user.application.ports.input;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

import java.util.Optional;
import java.util.UUID;

public interface GetUserByIdInputPort {
    Optional<UserEntityDomain> getById(UUID id);
}

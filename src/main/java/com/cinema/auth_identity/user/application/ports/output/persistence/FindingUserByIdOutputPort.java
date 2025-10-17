package com.cinema.auth_identity.user.application.ports.output.persistence;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

import java.util.Optional;
import java.util.UUID;

public interface FindingUserByIdOutputPort {
    Optional<UserEntityDomain> findById(UUID id);
}

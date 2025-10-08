package com.cinema.auth_identity.user.application.ports.output.persistence;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

import java.util.Optional;

public interface FindingUserByEmailOutputPort {
    Optional<UserEntityDomain> findByEmail(String email);
}

package com.cinema.auth_identity.user.application.ports.output.security.jwt;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

public interface GeneratingToken {

    String generateToken(UserEntityDomain userEntityDomain);
}

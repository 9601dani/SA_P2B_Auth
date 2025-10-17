package com.cinema.auth_identity.user.application.ports.output.persistence;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

public interface UpdateUserOutputPort {
    UserEntityDomain update(UserEntityDomain user);
}

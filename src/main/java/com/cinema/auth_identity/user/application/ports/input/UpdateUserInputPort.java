package com.cinema.auth_identity.user.application.ports.input;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

public interface UpdateUserInputPort {
    UserEntityDomain update(UserEntityDomain user);
}

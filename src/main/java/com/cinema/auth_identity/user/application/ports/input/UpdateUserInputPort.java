package com.cinema.auth_identity.user.application.ports.input;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.domain.model.UserUpdateDomain;

public interface UpdateUserInputPort {
    UserUpdateDomain update(UserUpdateDomain user);
}

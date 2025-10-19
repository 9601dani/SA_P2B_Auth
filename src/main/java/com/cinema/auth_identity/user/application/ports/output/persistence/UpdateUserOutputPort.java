package com.cinema.auth_identity.user.application.ports.output.persistence;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.domain.model.UserUpdateDomain;

public interface UpdateUserOutputPort {
    UserUpdateDomain update(UserUpdateDomain user);
}

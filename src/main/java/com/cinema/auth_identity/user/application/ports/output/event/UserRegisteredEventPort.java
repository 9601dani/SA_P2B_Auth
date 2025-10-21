package com.cinema.auth_identity.user.application.ports.output.event;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

public interface UserRegisteredEventPort {
    void publishUserRegistered(UserEntityDomain user, String code);
}

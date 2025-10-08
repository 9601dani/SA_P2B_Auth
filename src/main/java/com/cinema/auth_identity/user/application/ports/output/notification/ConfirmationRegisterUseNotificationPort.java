package com.cinema.auth_identity.user.application.ports.output.notification;

import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

public interface ConfirmationRegisterUseNotificationPort {
    void notifyConfirmRegister(UserEntityDomain user);
}

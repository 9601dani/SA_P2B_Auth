package com.cinema.auth_identity.user.application.ports.input;

import java.util.UUID;

public interface DeleteUserInputPort {
    void delete(UUID id);
}

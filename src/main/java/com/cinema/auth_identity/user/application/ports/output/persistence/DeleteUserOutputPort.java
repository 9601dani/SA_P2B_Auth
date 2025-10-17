package com.cinema.auth_identity.user.application.ports.output.persistence;

import java.util.UUID;

public interface DeleteUserOutputPort {
    void deleteById(UUID id);
}

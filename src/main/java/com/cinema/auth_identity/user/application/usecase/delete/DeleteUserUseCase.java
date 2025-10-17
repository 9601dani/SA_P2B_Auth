package com.cinema.auth_identity.user.application.usecase.delete;

import com.cinema.auth_identity.common.application.annotations.UseCase;
import com.cinema.auth_identity.user.application.ports.input.DeleteUserInputPort;
import com.cinema.auth_identity.user.application.ports.output.persistence.DeleteUserOutputPort;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class DeleteUserUseCase implements DeleteUserInputPort {

    private final DeleteUserOutputPort deleteUserOutputPort;

    @Override
    public void delete(UUID id) {
        deleteUserOutputPort.deleteById(id);
    }
}

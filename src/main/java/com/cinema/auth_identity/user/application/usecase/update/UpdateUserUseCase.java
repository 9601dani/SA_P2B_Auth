package com.cinema.auth_identity.user.application.usecase.update;

import com.cinema.auth_identity.common.application.annotations.UseCase;
import com.cinema.auth_identity.user.application.ports.input.UpdateUserInputPort;
import com.cinema.auth_identity.user.application.ports.output.persistence.UpdateUserOutputPort;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.domain.model.UserUpdateDomain;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class UpdateUserUseCase implements UpdateUserInputPort {

    private final UpdateUserOutputPort updateUserOutputPort;

    @Override
    public UserUpdateDomain update(UserUpdateDomain user) {
        return updateUserOutputPort.update(user);
    }
}

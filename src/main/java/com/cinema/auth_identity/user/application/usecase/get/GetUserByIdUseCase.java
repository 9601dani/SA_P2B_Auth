package com.cinema.auth_identity.user.application.usecase.get;

import com.cinema.auth_identity.common.application.annotations.UseCase;
import com.cinema.auth_identity.user.application.ports.input.GetUserByIdInputPort;
import com.cinema.auth_identity.user.application.ports.output.persistence.FindingUserByIdOutputPort;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class GetUserByIdUseCase implements GetUserByIdInputPort {

    private final FindingUserByIdOutputPort findingUserByIdOutputPort;

    @Override
    public Optional<UserEntityDomain> getById(UUID id) {
        return findingUserByIdOutputPort.findById(id);
    }
}

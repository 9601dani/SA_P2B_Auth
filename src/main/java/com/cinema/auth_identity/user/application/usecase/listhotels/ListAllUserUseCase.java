package com.cinema.auth_identity.user.application.usecase.listhotels;

import com.cinema.auth_identity.common.application.annotations.UseCase;
import com.cinema.auth_identity.user.application.ports.input.ListAllUserInputPort;
import com.cinema.auth_identity.user.application.ports.output.persistence.FindingAllUserOutputPort;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class ListAllUserUseCase implements ListAllUserInputPort {

    private final FindingAllUserOutputPort findingAllUserOutputPort;

    @Override
    public List<UserEntityDomain> listAll() {
        return findingAllUserOutputPort.findAll();
    }
}

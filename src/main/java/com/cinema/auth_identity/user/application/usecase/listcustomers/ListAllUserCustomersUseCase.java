package com.cinema.auth_identity.user.application.usecase.listcustomers;

import com.cinema.auth_identity.common.application.annotations.UseCase;
import com.cinema.auth_identity.user.application.ports.input.ListAllUserCustomersInputPort;
import com.cinema.auth_identity.user.application.ports.output.persistence.ListAllUserCustomersOutputPort;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class ListAllUserCustomersUseCase implements ListAllUserCustomersInputPort {

    private final ListAllUserCustomersOutputPort listAllUserCustomersOutputPort;

    @Override
    public List<UserEntityDomain> listAllCustomers() {
        return listAllUserCustomersOutputPort.listAllCustomers();
    }
}

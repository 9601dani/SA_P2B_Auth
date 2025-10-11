package com.cinema.auth_identity.role.application.usecase;

import com.cinema.auth_identity.common.application.annotations.UseCase;
import com.cinema.auth_identity.role.application.ports.input.ListAllRolesWithoutAdminInputPort;
import com.cinema.auth_identity.role.application.ports.output.FindingAllRolesWithoutAdminSisOutputPort;
import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class ListAllRolesWithoutAdminSisUseCase implements ListAllRolesWithoutAdminInputPort {

    private final FindingAllRolesWithoutAdminSisOutputPort findingAllRolesWithoutAdminSis;


    @Override
    public List<RoleDomainEntity> listAllRoles() {
        return findingAllRolesWithoutAdminSis.findAllRolesWithoutAdminSis();
    }
}

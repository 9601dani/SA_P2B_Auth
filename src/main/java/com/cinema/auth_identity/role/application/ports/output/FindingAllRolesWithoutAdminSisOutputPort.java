package com.cinema.auth_identity.role.application.ports.output;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;

import java.util.List;

public interface FindingAllRolesWithoutAdminSisOutputPort {
    List<RoleDomainEntity> findAllRolesWithoutAdminSis();
}

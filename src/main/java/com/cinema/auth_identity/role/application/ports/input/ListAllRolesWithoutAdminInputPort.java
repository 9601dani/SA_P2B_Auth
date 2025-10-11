package com.cinema.auth_identity.role.application.ports.input;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;

import java.util.List;

public interface ListAllRolesWithoutAdminInputPort {
    List<RoleDomainEntity> listAllRoles();
}

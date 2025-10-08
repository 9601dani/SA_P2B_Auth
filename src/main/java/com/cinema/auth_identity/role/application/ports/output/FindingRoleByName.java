package com.cinema.auth_identity.role.application.ports.output;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;

public interface FindingRoleByName {
    RoleDomainEntity existsByName(String name);
}

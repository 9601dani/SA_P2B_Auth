package com.cinema.auth_identity.role.infrastructure.output.persistence.mapper;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import com.cinema.auth_identity.role.infrastructure.output.persistence.entity.RoleDBEntity;
import org.springframework.stereotype.Component;

@Component
public class RolePersistenceMapper {

    public RoleDomainEntity toDomain(RoleDBEntity role) {
        return new RoleDomainEntity(role);
    }
}

package com.cinema.auth_identity.role.infrastructure.output.persistence;

import com.cinema.auth_identity.common.application.exception.RoleNotExist;
import com.cinema.auth_identity.common.infrastructure.annotation.PersistenceAdapter;
import com.cinema.auth_identity.role.application.ports.output.FindingRoleByName;
import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import com.cinema.auth_identity.role.infrastructure.output.persistence.entity.RoleDBEntity;
import com.cinema.auth_identity.role.infrastructure.output.persistence.repository.RoleDBRepository;
import lombok.RequiredArgsConstructor;


@PersistenceAdapter
@RequiredArgsConstructor
public class RoleRepositoryOutputAdapter implements FindingRoleByName {

    private final RoleDBRepository roleDBRepository;

    @Override
    public RoleDomainEntity existsByName(String name) {
        // converir a mayusculas
        name = name.toUpperCase();

        RoleDBEntity roleDBEntity = roleDBRepository.findByName(name)
                .orElseThrow(() -> new RoleNotExist("Rol no existe"));

        return new RoleDomainEntity(roleDBEntity);
    }
}

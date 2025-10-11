package com.cinema.auth_identity.role.infrastructure.output.persistence;

import com.cinema.auth_identity.common.application.exception.RoleNotExist;
import com.cinema.auth_identity.common.infrastructure.annotation.PersistenceAdapter;
import com.cinema.auth_identity.role.application.ports.output.FindingAllRolesWithoutAdminSisOutputPort;
import com.cinema.auth_identity.role.application.ports.output.FindingRoleByName;
import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import com.cinema.auth_identity.role.infrastructure.output.persistence.entity.RoleDBEntity;
import com.cinema.auth_identity.role.infrastructure.output.persistence.mapper.RolePersistenceMapper;
import com.cinema.auth_identity.role.infrastructure.output.persistence.repository.RoleDBRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;


@PersistenceAdapter
@RequiredArgsConstructor
public class RoleRepositoryOutputAdapter implements FindingRoleByName, FindingAllRolesWithoutAdminSisOutputPort {

    private final RoleDBRepository roleDBRepository;
    private final RolePersistenceMapper mapper;

    @Override
    public RoleDomainEntity existsByName(String name) {
        // converir a mayusculas
        name = name.toUpperCase();

        RoleDBEntity roleDBEntity = roleDBRepository.findByName(name)
                .orElseThrow(() -> new RoleNotExist("Rol no existe"));

        return new RoleDomainEntity(roleDBEntity);
    }

    @Override
    public List<RoleDomainEntity> findAllRolesWithoutAdminSis() {

        List<RoleDBEntity> roles = roleDBRepository.findAllByNameNot("ADMIN_SIS");

        return roles.stream()
                .map(mapper::toDomain)
                .toList();
    }
}

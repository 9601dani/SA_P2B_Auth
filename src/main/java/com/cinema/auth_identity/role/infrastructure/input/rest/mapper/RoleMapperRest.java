package com.cinema.auth_identity.role.infrastructure.input.rest.mapper;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import com.cinema.auth_identity.role.infrastructure.input.rest.dto.RolesResponseDto;
import org.springframework.stereotype.Component;

@Component
public class RoleMapperRest {

    public RolesResponseDto toResponseDto(RoleDomainEntity role) {
        return RolesResponseDto.builder()
                .name(role.getName())
                .id(role.getId())
                .build();
    }
}

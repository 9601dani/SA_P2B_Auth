package com.cinema.auth_identity.user.infrastructure.inputadapter.mapper;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.infrastructure.inputadapter.dto.userVRequestDto;
import com.cinema.auth_identity.user.infrastructure.inputadapter.dto.userVResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapperRest {

    public static userVResponseDto toResponse(UserEntityDomain domain) {
        return new userVResponseDto(
                domain.getId(),
                domain.getEmail(),
                domain.getFullName(),
                domain.getRoleDomainEntity() != null ? domain.getRoleDomainEntity().getId() : null,
                domain.isStatus()
        );
    }

    public static List<userVResponseDto> toResponseList(List<UserEntityDomain> domainList) {
        return domainList.stream()
                .map(UserMapperRest::toResponse)
                .collect(Collectors.toList());
    }

    public static UserEntityDomain toDomain(userVRequestDto dto) {
        RoleDomainEntity role = null;

        if (dto.getRoleId() != null) {
            role = new RoleDomainEntity(dto.getRoleId(), dto.getRoleName());
        } else if (dto.getRoleName() != null) {
            role = new RoleDomainEntity(dto.getRoleName());
        }

        UserEntityDomain domain = new UserEntityDomain(
                dto.getEmail(),
                dto.getPassword(),
                dto.getStatus() != null ? dto.getStatus() : true,
                role,
                dto.getFullName()
        );
        domain.setId(dto.getId());
        return domain;
    }
}
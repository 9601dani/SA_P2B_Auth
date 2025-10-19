package com.cinema.auth_identity.user.infrastructure.inputadapter.mapper;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.domain.model.UserUpdateDomain;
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

    public static UserUpdateDomain toDomain(userVRequestDto dto) {
        RoleDomainEntity role = null;
        if (dto.getRoleId() != null) {
            role = new RoleDomainEntity(dto.getRoleId(), dto.getRoleName());
        } else if (dto.getRoleName() != null) {
            role = new RoleDomainEntity(dto.getRoleName());
        }

        UserUpdateDomain domain = new UserUpdateDomain();
        domain.setEmail(dto.getEmail());
        domain.setPassword(dto.getPassword());
        domain.setFullName(dto.getFullName());
        domain.setRoleDomainEntity(role);
        domain.setStatus(dto.getStatus());
        domain.setId(dto.getId());

        return domain;
    }


    public static userVResponseDto toResponse(UserUpdateDomain domain) {
        return new userVResponseDto(
                domain.getId(),
                domain.getEmail(),
                domain.getFullName(),
                domain.getRoleDomainEntity() != null ? domain.getRoleDomainEntity().getId() : null,
                domain.getStatus()
        );
    }

}
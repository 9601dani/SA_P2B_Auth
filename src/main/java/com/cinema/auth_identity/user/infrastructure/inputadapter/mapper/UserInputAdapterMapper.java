package com.cinema.auth_identity.user.infrastructure.inputadapter.mapper;


import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.infrastructure.inputadapter.dto.UserResponseDto;
import org.springframework.stereotype.Component;

@Component
public class UserInputAdapterMapper {

    public UserResponseDto toResponseDto(UserEntityDomain userEntityDomain){
        if (userEntityDomain == null) {
            return null;
        }

        return UserResponseDto.builder()
                .id(userEntityDomain.getId())
                .roleName(userEntityDomain.getRoleDomainEntity().getName())
                .email(userEntityDomain.getEmail())
                .active(userEntityDomain.isStatus())
                .fullName(userEntityDomain.getFullName())
                .build();
    }
}

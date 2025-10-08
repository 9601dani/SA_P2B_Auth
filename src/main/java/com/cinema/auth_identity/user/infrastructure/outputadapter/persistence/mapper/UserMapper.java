package com.cinema.auth_identity.user.infrastructure.outputadapter.persistence.mapper;


import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import com.cinema.auth_identity.role.infrastructure.output.persistence.entity.RoleDBEntity;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.infrastructure.outputadapter.persistence.entity.UserDBEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserEntityDomain toDomain(UserDBEntity userDBEntity){
        if (userDBEntity == null) return null;

        return new UserEntityDomain(userDBEntity.getId(),
                userDBEntity.getEmail(),
                userDBEntity.getPassword(),
                userDBEntity.getFullName(),
                userDBEntity.isStatus(),
                new RoleDomainEntity(userDBEntity.getRole())
                );
    }

    public UserDBEntity toDBEntity(UserEntityDomain userDomain, RoleDBEntity role){
        if (userDomain == null) return null;

        return UserDBEntity.builder()
                .id(userDomain.getId())
                .email(userDomain.getEmail())
                .password(userDomain.getPassword())
                .fullName(userDomain.getFullName())
                .status(userDomain.isStatus())
                .role(role)
                .build();
    }

}

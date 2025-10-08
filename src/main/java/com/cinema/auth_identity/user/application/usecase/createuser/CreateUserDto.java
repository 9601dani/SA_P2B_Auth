package com.cinema.auth_identity.user.application.usecase.createuser;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import lombok.AllArgsConstructor;
import lombok.Value;


@Value
@AllArgsConstructor
public class CreateUserDto {

    String email;
    String password;
    String fullName;
    String Role;

    public UserEntityDomain toDomain(){
        return new UserEntityDomain(email,password,true,new RoleDomainEntity(Role), fullName);
    }
}

package com.cinema.auth_identity.user.domain.model;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class UserUpdateDomain {

    private UUID id;
    private String email;
    private String fullName;
    private String password;
    private Boolean status;
    private RoleDomainEntity roleDomainEntity;

}
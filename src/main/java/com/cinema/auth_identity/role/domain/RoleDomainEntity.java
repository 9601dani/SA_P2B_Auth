package com.cinema.auth_identity.role.domain;

import com.cinema.auth_identity.role.infrastructure.output.persistence.entity.RoleDBEntity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RoleDomainEntity {
    String name;
    long id;

    public RoleDomainEntity(RoleDBEntity roleDBEntity){
        this.name = roleDBEntity.getName();
        this.id = roleDBEntity.getId();
    }

    public RoleDomainEntity(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public RoleDomainEntity(String name) {
        this.name = name;
    }
}

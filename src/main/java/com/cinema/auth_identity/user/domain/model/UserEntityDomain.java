package com.cinema.auth_identity.user.domain.model;

import com.cinema.auth_identity.role.domain.RoleDomainEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
public class UserEntityDomain {

    private UUID id;
    private String email;
    private String fullName;
    private String password;
    private boolean status;
    private RoleDomainEntity roleDomainEntity;
    private String token;

    public UserEntityDomain(UUID id, String email, String password, String fullName, boolean status, RoleDomainEntity roleDomainEntity) {
        this.id = id;
        this.status = status;
        this.password = password;
        this.email = email;
        this.roleDomainEntity = roleDomainEntity;
        this.fullName = fullName;
        this.validate();
    }

    public UserEntityDomain(String email, String password, boolean status, RoleDomainEntity roleDomainEntity, String fullName) {
        this.status = status;
        this.password = password;
        this.email = email;
        this.roleDomainEntity = roleDomainEntity;
        this.fullName = fullName;
        this.validate();
    }

    private void validate() {
        if (Objects.isNull(this.email) || this.email.isBlank()) {
            throw new IllegalArgumentException("El email no puede ser nulo o vacío");
        }
        if (Objects.isNull(this.password) || this.password.isBlank()) {
            throw new IllegalArgumentException("La contraseña no puede ser nula o vacía");
        }
        if (Objects.isNull(this.roleDomainEntity)) {
            throw new IllegalArgumentException("El rol no puede ser nulo");
        }
    }
}

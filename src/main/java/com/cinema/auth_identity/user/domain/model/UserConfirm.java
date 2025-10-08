package com.cinema.auth_identity.user.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserConfirm {
    private String email;
    private String code;
}

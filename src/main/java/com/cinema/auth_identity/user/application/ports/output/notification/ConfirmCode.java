package com.cinema.auth_identity.user.application.ports.output.notification;

public interface ConfirmCode {
    boolean confirmCode(String email, String code);
}

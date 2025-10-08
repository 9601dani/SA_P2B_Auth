package com.cinema.auth_identity.user.application.ports.output.notification;

public interface GenerateCodeConfirm {
    String generateConfirmCode(String key);
}

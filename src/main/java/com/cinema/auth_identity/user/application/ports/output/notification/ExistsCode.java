package com.cinema.auth_identity.user.application.ports.output.notification;

public interface ExistsCode {
    boolean existsCode(String key, String code);
}

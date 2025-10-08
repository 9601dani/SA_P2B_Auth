package com.cinema.auth_identity.user.application.ports.output.security.encript;

public interface PasswordEncoderPort {
    String encode(String rawPassword);
}
package com.cinema.auth_identity.user.infrastructure.outputadapter.security;
import static org.springframework.security.authentication.UsernamePasswordAuthenticationToken.unauthenticated;

import com.cinema.auth_identity.user.application.ports.output.security.UnAuthenticated;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UnAuthenticatedOutputAdapter implements UnAuthenticated {

    @Override
    public Authentication unauthenticatedUser(String email, String password) {
        return unauthenticated(email, password);
    }
}

package com.cinema.auth_identity.user.infrastructure.outputadapter.security.jwt;


import com.cinema.auth_identity.config.infrastructure.property.TokenProperty;
import com.cinema.auth_identity.user.application.ports.output.security.jwt.GeneratingToken;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GenereteTokenOutputAdapter implements GeneratingToken {

    private final JwtEncoder jwtEncoder;
    private final TokenProperty tokenProperty;

    @Override
    public String generateToken(UserEntityDomain userEntityDomain) {
        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("auth-identity")
                .issuedAt(now)
                .expiresAt(now.plus(tokenProperty.expirationTime(), tokenProperty.timeUnit()))
                .subject(String.valueOf(userEntityDomain.getId()))
                .claim("auths", List.of("ROLE_".concat(userEntityDomain.getRoleDomainEntity().getName())))
                .claim("id", userEntityDomain.getId())
                .claim("email", userEntityDomain.getEmail())
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }
}

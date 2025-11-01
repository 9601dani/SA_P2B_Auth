package com.cinema.auth_identity.user.application.usecase.confirmcode;


import com.cinema.auth_identity.common.application.annotations.UseCase;
import com.cinema.auth_identity.common.infrastructure.exception.FailedAuthenticateException;
import com.cinema.auth_identity.user.application.ports.input.ConfirmationCodeInputPort;
import com.cinema.auth_identity.user.application.ports.output.event.UserCreateWalletEventPort;
import com.cinema.auth_identity.user.application.ports.output.notification.ConfirmCode;
import com.cinema.auth_identity.user.application.ports.output.persistence.FindingUserByEmailOutputPort;
import com.cinema.auth_identity.user.application.ports.output.security.jwt.GeneratingToken;
import com.cinema.auth_identity.user.domain.model.UserConfirm;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class ConfirmCodeUserCase implements ConfirmationCodeInputPort {

    private final ConfirmCode confirmCode;
    private final FindingUserByEmailOutputPort findingUserByEmailOutputPort;
    private final GeneratingToken generatingToken;
    private final UserCreateWalletEventPort userCreateWalletEventPort;

    @Override
    public UserEntityDomain confirmCode(ConfirmCodeUseDto confirmCodeUseDto) {

        UserConfirm userConfirm = confirmCodeUseDto.toDomain();

        boolean confirmed = confirmCode.confirmCode(userConfirm.getEmail(),
                userConfirm.getCode());

        if (!confirmed) {
            throw new FailedAuthenticateException("No se pudo confirmar la cuenta");
        }

        var userConfirmation = findingUserByEmailOutputPort.findByEmail(userConfirm.getEmail())
                .map(user -> { user.setToken(generatingToken.generateToken(user)); return user; })
                .orElseThrow(() -> new InsufficientAuthenticationException("No se encontro el registro del usuario"));

        // TODO: enviar evento para crear su wallet
        userCreateWalletEventPort.publishUserCreateWallet(userConfirmation.getId());

        return userConfirmation;
    }
}

package com.cinema.auth_identity.user.infrastructure.outputadapter.notifcation.email;


import com.cinema.auth_identity.common.infrastructure.exception.RequestConflictException;
import com.cinema.auth_identity.user.application.ports.output.notification.ConfirmCode;
import com.cinema.auth_identity.user.application.ports.output.notification.ConfirmationRegisterUseNotificationPort;
import com.cinema.auth_identity.user.application.ports.output.notification.ExistsCode;
import com.cinema.auth_identity.user.application.ports.output.notification.GenerateCodeConfirm;
import com.cinema.auth_identity.user.application.ports.output.render.RenderTemplate;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;


@Component
@RequiredArgsConstructor
public class EmailOutputAdapter implements ConfirmationRegisterUseNotificationPort {

    private final GenerateCodeConfirm generateConfirmCode;
    private final ExistsCode existsCode;
    private final ConfirmCode confirmCode;
    private final RenderTemplate renderTemplate;
    private final SendEmail sendEmail;

    @Override
    public void notifyConfirmRegister(UserEntityDomain user) {
        String code = generateConfirmCode.generateConfirmCode(user.getEmail());
        // logica en en otro servicio
        Map<String, Object> templateVariables = Map.of("code", code.toCharArray(), "user", user);
        String confirmationHtml = renderTemplate.renderTemplate("sign-up-confirmation", templateVariables);
        try {
            sendEmail.sendHtmlEmail("E-Health", user.getEmail(),
                    "Confirmacion de usuario en ComerYDormir", confirmationHtml);
        } catch (MessagingException e) {
            throw new RequestConflictException("No se pudo enviar el correo de confirmacion");
        }
    }
}

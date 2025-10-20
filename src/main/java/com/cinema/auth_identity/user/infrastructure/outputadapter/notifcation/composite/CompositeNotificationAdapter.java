package com.cinema.auth_identity.user.infrastructure.outputadapter.notifcation.composite;

import com.cinema.auth_identity.user.application.ports.output.notification.ConfirmationRegisterUseNotificationPort;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.infrastructure.outputadapter.event.UserRegistrationEventPublisher;
import com.cinema.auth_identity.user.infrastructure.outputadapter.notifcation.email.EmailOutputAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
@RequiredArgsConstructor
public class CompositeNotificationAdapter implements ConfirmationRegisterUseNotificationPort {

    // Hago esto porque tuve un conflicto de doble injections para no tener conflictos en el bean
    private final EmailOutputAdapter emailOutputAdapter;
    private final UserRegistrationEventPublisher eventPublisher;

    @Override
    public void notifyConfirmRegister(UserEntityDomain user) {
        // Enviamos el correo de notificacion
        emailOutputAdapter.notifyConfirmRegister(user);

        // Quitamos el evento xD lo estaba enviado al correo
       // eventPublisher.notifyConfirmRegister(user);
    }

}

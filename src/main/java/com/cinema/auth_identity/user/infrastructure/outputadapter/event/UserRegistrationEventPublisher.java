package com.cinema.auth_identity.user.infrastructure.outputadapter.event;

import com.cinema.auth_identity.common.application.exception.NotificationSendException;
import com.cinema.auth_identity.user.application.ports.output.event.UserRegisteredEventPort;
import com.cinema.auth_identity.user.application.ports.output.notification.ConfirmationRegisterUseNotificationPort;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Component;
import org.springframework.core.env.Environment;
import java.util.HashMap;
import java.util.Map;


@Component
public class UserRegistrationEventPublisher implements UserRegisteredEventPort {

    private final AmqpTemplate amqpTemplate;
    private final String exchange;
    private final String routingKey;

    public UserRegistrationEventPublisher(AmqpTemplate amqpTemplate, Environment env) {
        this.amqpTemplate = amqpTemplate;
        // Aqui se declara la configuración que usamos en el YAML o que colocamos ahí
        this.exchange = env.getProperty("rabbitmq.exchange", "user.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.registered", "user.registered");
    }

    @Override
    public void publishUserRegistered(UserEntityDomain user) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("codigo", user.getId().toString());
            payload.put("email", user.getEmail());
            payload.put("username", user.getFullName());

            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            throw new NotificationSendException("Error enviando evento de registro a RabbitMQ", e);
        }
    }
}

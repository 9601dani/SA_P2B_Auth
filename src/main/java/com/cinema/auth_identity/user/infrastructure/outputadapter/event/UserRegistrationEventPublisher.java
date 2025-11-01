package com.cinema.auth_identity.user.infrastructure.outputadapter.event;

import com.cinema.auth_identity.common.application.exception.NotificationSendException;
import com.cinema.auth_identity.user.application.ports.output.event.UserCreateWalletEventPort;
import com.cinema.auth_identity.user.application.ports.output.event.UserRegisteredEventPort;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Component;
import org.springframework.core.env.Environment;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


@Component
public class UserRegistrationEventPublisher implements UserRegisteredEventPort, UserCreateWalletEventPort {

    private final AmqpTemplate amqpTemplate;

    private final String userExchange;
    private final String userRegisteredRouting;

    private final String walletExchange;
    private final String walletCreatedRouting;

    public UserRegistrationEventPublisher(AmqpTemplate amqpTemplate, Environment env) {
        this.amqpTemplate = amqpTemplate;

        this.userExchange = env.getProperty("rabbitmq.exchange.user", "user.exchange");
        this.userRegisteredRouting = env.getProperty("rabbitmq.routing.registered", "user.registered");

        this.walletExchange = env.getProperty("rabbitmq.exchange.wallet", "wallet.exchange");
        this.walletCreatedRouting = env.getProperty("rabbitmq.routing.wallet_created", "wallet.created");
    }

    @Override
    public void publishUserRegistered(UserEntityDomain user, String code) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("code", code.toCharArray());
            payload.put("email", user.getEmail());
            payload.put("username", user.getFullName());

            amqpTemplate.convertAndSend(userExchange, userRegisteredRouting, payload);

        } catch (Exception e) {
            throw new NotificationSendException("Error enviando evento de registro de usuario", e);
        }
    }

    @Override
    public void publishUserCreateWallet(UUID userId) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("ownerId", userId);
            payload.put("ownerType", "user");
            amqpTemplate.convertAndSend(walletExchange, walletCreatedRouting, payload);
        } catch (Exception e) {
            throw new NotificationSendException("Error enviando evento de creación de wallet", e);
        }
    }
}


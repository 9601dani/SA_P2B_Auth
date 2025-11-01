package com.cinema.auth_identity.user.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    // === USER  ===
    @Value("${rabbitmq.exchange.user:user.exchange}")
    private String userExchange;

    @Value("${rabbitmq.routing.registered:user.registered}")
    private String userRegisteredRoutingKey;

    @Value("${rabbitmq.queues.user_register_confirm:user.registered.queue}")
    private String userRegisterQueue;

    // === WALLET ===
    @Value("${rabbitmq.exchange.wallet:wallet.exchange}")
    private String walletExchange;

    @Value("${rabbitmq.routing.wallet_created:wallet.created}")
    private String walletRoutingKey;

    @Value("${rabbitmq.queues.wallet_created_notify: wallet.created.queue}")
    private String walletRegisterQueue;

    // === USER CONFIGURATION ===
    @Bean
    public TopicExchange userExchange() {
        return new TopicExchange(userExchange, true, false);
    }

    @Bean
    public Queue userRegisterQueue() {
        return new Queue(userRegisterQueue, true);
    }

    @Bean
    public Binding userBinding(Queue userRegisterQueue, TopicExchange userExchange) {
        return BindingBuilder.bind(userRegisterQueue)
                .to(userExchange)
                .with(userRegisteredRoutingKey);
    }

    // === WALLET CONFIGURATION ===
    @Bean
    public TopicExchange walletExchange() {
        return new TopicExchange(walletExchange, true, false);
    }

    @Bean
    public Queue walletQueue() {
        return new Queue(walletRegisterQueue, true);
    }

    @Bean
    public Binding walletBinding(Queue walletQueue, TopicExchange walletExchange) {
        return BindingBuilder.bind(walletQueue)
                .to(walletExchange)
                .with(walletRoutingKey);
    }

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         Jackson2JsonMessageConverter converter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter);
        return rabbitTemplate;
    }
}

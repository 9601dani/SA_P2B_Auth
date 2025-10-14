package com.cinema.auth_identity.user.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${rabbitmq.exchange:user.exchange}")
    private String exchangeName;

    @Value("${rabbitmq.routing.registered:user.registered}")
    private String routingRegistered;

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchangeName, true, false);
    }

    @Bean
    public Queue registeredQueue() {
        return new Queue("user.registered.queue", true);
    }

    @Bean
    public Binding bindingRegistered(Queue registeredQueue, TopicExchange exchange) {
        return BindingBuilder.bind(registeredQueue)
                .to(exchange)
                .with(routingRegistered);
    }
}

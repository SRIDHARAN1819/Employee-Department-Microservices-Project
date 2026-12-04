package com.company.department.config;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE = "employee.queue";
    public static final String EXCHANGE = "employee.exchange";
    public static final String ROUTING_KEY = "employee.routingkey";

    @Bean
    public Queue employeeQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public DirectExchange employeeExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public Binding employeeBinding() {
        return BindingBuilder
                .bind(employeeQueue())
                .to(employeeExchange())
                .with(ROUTING_KEY);
    }

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
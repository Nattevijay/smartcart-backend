package com.smartcart.productservice.config;

import org.springframework.context.annotation.Configuration;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

@Configuration
public class RabbitConfig {

    @Value("${rabbit.activity.queue}")
    private String activityQueue;
    @Value("${rabbit.activity.exchange}")
    private String activityExchange;
    @Value("${rabbit.activity.routingKey}")
    private String activityRoutingKey;


    @Bean
    public Queue activityQueue(){
        return new Queue(activityQueue);
    }

    @Bean
    public DirectExchange activityExchange() {
        return new DirectExchange(activityExchange);
    }

    @Bean
    public Binding activityBinding() {
        return BindingBuilder.bind(activityQueue()).to(activityExchange()).with(activityRoutingKey);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }

}

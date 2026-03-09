package com.jfbarahonag.emailservice.config;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // message converter
    @Bean
    public MessageConverter converter() {
        return new JacksonJsonMessageConverter();
    }

    //template
    @Bean
    public AmqpTemplate template(ConnectionFactory factory) {
        var template = new RabbitTemplate(factory);
        template.setMessageConverter(converter());
        return template;

    }
}

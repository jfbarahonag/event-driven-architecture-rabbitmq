package com.jfbarahonag.orderservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${eda.broker.order.queue.name}")
    private String orderQueue;

    @Value("${eda.broker.order.exchange.name}")
    private String orderExchange;

    @Value("${eda.broker.order.routing-key}")
    private String routingKey;

    // queue
    @Bean
    public Queue orderQueue() {
        return new Queue(orderQueue);
    }

    //exchange
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(orderExchange);
    }

    // binding
    @Bean
    public Binding binding() {
        return BindingBuilder
                .bind(orderQueue())
                .to(exchange())
                .with(routingKey);
    }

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

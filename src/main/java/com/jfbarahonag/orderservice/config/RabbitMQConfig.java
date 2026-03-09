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

    @Value("${eda.broker.order.exchange.name}")
    private String orderExchange;

    @Value("${eda.broker.order-stock.routing-key}")
    private String orderRoutingKey;

    @Value("${eda.broker.order-email.routing-key}")
    private String emailRoutingKey;

    @Value("${eda.broker.order.queue.name}")
    private String orderQueue;

    @Value("${eda.broker.email.queue.name}")
    private String emailQueue;

    // queue
    @Bean
    public Queue orderQueue() {
        return new Queue(orderQueue);
    }

    @Bean
    public Queue emailQueue() {
        return new Queue(emailQueue);
    }

    //exchange
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(orderExchange);
    }

    // binding
    @Bean
    public Binding orderBinding() {
        return BindingBuilder
                .bind(orderQueue())
                .to(exchange())
                .with(orderRoutingKey);
    }

    @Bean
    public Binding emailBinding() {
        return BindingBuilder
                .bind(emailQueue())
                .to(exchange())
                .with(emailRoutingKey);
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

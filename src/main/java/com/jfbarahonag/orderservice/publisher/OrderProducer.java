package com.jfbarahonag.orderservice.publisher;

import com.jfbarahonag.orderservice.dto.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderProducer {

    @Value("${eda.broker.order.exchange.name}")
    private String exchange;

    @Value("${eda.broker.order.routing-key}")
    private String routingKey;

    private final RabbitTemplate template;

    public void sendMessage(OrderEvent event) {
        template.convertAndSend(exchange, routingKey, event);
        log.info(String.format("[Order event sent] - %s", event));
    }

}

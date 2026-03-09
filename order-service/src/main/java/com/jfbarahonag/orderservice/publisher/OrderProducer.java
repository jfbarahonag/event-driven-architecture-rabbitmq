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

    @Value("${eda.broker.order-stock.routing-key}")
    private String orderRoutingKey;

    @Value("${eda.broker.order-email.routing-key}")
    private String emailRoutingKey;

    private final RabbitTemplate template;

    public void sendMessage(OrderEvent event) {
        // send to order queue
        template.convertAndSend(exchange, orderRoutingKey, event);
        // send to email queue
        template.convertAndSend(exchange, emailRoutingKey, event);

        log.info(String.format("[Order event sent] - %s", event));
    }

}

package com.jfbarahonag.stockservice.consumer;

import com.jfbarahonag.stockservice.dto.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderConsumer {

    @RabbitListener(queues = {"${eda.broker.order.queue.name}"})
    public void consume(OrderEvent event) {
        log.info(String.format("[STOCK]-[Order event received] - %s", event));
    }
}

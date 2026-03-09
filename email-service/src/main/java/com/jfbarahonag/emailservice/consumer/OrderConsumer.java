package com.jfbarahonag.emailservice.consumer;

import com.jfbarahonag.emailservice.dto.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderConsumer {

    @RabbitListener(queues = {"${eda.broker.email.queue.name}"})
    public void consume(OrderEvent event) {
        log.info(String.format("[EMAIL]-[Order event received] - %s", event));
    }
}

package com.jfbarahonag.orderservice.controller;

import com.jfbarahonag.orderservice.dto.GenericResponse;
import com.jfbarahonag.orderservice.dto.Order;
import com.jfbarahonag.orderservice.dto.OrderEvent;
import com.jfbarahonag.orderservice.publisher.OrderProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/order/v1")
@RequiredArgsConstructor
public class OrderController {

    private final OrderProducer orderProducer;

    @PostMapping("/orders")
    public ResponseEntity<GenericResponse> placeOrder(@RequestBody Order order) {
        var newOrder = new Order(
                UUID.randomUUID().toString(),
                order.name(),
                order.quantity(),
                order.price()
        );

        var orderEvent = new OrderEvent(
                "PENDING",
                "Order is in pending status",
                newOrder
        );

        orderProducer.sendMessage(orderEvent);

        return ResponseEntity.ok().body(new GenericResponse(newOrder));
    }
}

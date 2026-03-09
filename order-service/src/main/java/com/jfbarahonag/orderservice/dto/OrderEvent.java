package com.jfbarahonag.orderservice.dto;

public record OrderEvent(
        String status, //pending, progress, completed
        String message,
        Order order
) {
}

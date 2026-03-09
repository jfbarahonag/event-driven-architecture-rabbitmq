package com.jfbarahonag.stockservice.dto;

public record OrderEvent(
        String status, //pending, progress, completed
        String message,
        Order order
) {
}

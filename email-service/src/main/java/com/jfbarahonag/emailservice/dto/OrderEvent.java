package com.jfbarahonag.emailservice.dto;

public record OrderEvent(
        String status, //pending, progress, completed
        String message,
        Order order
) {
}

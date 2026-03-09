package com.jfbarahonag.emailservice.dto;

public record Order(
        String orderId,
        String name,
        Integer quantity,
        Double price
) {
}
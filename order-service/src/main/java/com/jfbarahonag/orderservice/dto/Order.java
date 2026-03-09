package com.jfbarahonag.orderservice.dto;

public record Order(
        String orderId,
        String name,
        Integer quantity,
        Double price
) {
}

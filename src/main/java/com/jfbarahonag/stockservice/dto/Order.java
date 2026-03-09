package com.jfbarahonag.stockservice.dto;

public record Order(
        String orderId,
        String name,
        Integer quantity,
        Double price
) {
}

package com.cajitalabs.order_manager.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemRequestDTO {
    private String productName;
    private BigDecimal price;
    private Integer quantity;
}

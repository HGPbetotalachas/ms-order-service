package com.cajitalabs.order_manager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class OrderItemResponseDTO {
    private String productName;
    private BigDecimal price;
    private Integer quantity;
}

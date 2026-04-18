package com.cajitalabs.order_manager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponseDTO {
    private Long id;
    private String customerName;
    private BigDecimal total;
    private String status;
    private List<OrderItemResponseDTO> items;
}

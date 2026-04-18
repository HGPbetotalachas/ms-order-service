package com.cajitalabs.order_manager.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.constraints.*;

@Data
public class OrderRequestDTO {
    @NotBlank(message = "customerName is required")
    private String customerName;
    private List<OrderItemRequestDTO> items;
}

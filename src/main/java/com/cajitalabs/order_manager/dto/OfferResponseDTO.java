package com.cajitalabs.order_manager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@AllArgsConstructor
@Data
public class OfferResponseDTO {
    private BigDecimal discount;
    private BigDecimal finalTotal;
    private String appliedRule;
}

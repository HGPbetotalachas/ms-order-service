package com.cajitalabs.order_manager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class OfferRequestDTO {
    private BigDecimal total;
    private String cardType;
    private Boolean firstPurchase;
}

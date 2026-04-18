package com.cajitalabs.order_manager.service;

import com.cajitalabs.order_manager.dto.OfferRequestDTO;
import com.cajitalabs.order_manager.dto.OfferResponseDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OfferService {
    private final RestTemplate restTemplate;
    private static final Logger logger = LogManager.getLogger(OfferService.class);
    @Autowired
    OfferClient offerClient;

    @CircuitBreaker(name = "offersService", fallbackMethod = "fallbackOffer")
    public OfferResponseDTO getOffer(BigDecimal total) {
        return offerClient.getOffer(total);
    }
    public OfferResponseDTO fallbackOffer(BigDecimal total, Throwable t) {

        logger.error("Fallback triggered. total={}, error={}", total, t.getMessage());

        return new OfferResponseDTO(
                BigDecimal.ZERO,
                total,
                "CIRCUIT_BREAKER_FALLBACK"
        );
    }
}

package com.cajitalabs.order_manager.service;

import com.cajitalabs.order_manager.dto.OfferRequestDTO;
import com.cajitalabs.order_manager.dto.OfferResponseDTO;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

import org.apache.logging.log4j.Logger;
import org.springframework.web.client.RestTemplate;


//clase para realizar post y realizar intentos en caso de ser necesario
@Service
@RequiredArgsConstructor
public class OfferClient {
    private final static Logger logger= LogManager.getLogger(OfferClient.class);
    private final RestTemplate restTemplate;
    @Retry(name="offersService")
    public OfferResponseDTO getOffer(BigDecimal total) {
        logger.info("Calling offers-service...");
        //url para usar sin docker
        String url = "http://localhost:8081/offers/calculate";
        //String url = "http://offers:8080/offers/calculate";
        OfferRequestDTO request = new OfferRequestDTO(
                total,
                "CREDIT",
                true
        );
        OfferResponseDTO response= restTemplate.postForObject(url, request, OfferResponseDTO.class);
        logger.info("Received response from offers-service: {}", response);
        return response;
    }
}

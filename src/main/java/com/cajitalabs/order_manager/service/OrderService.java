package com.cajitalabs.order_manager.service;

import com.cajitalabs.order_manager.dto.*;
import com.cajitalabs.order_manager.entity.Order;
import com.cajitalabs.order_manager.entity.OrderItem;
import com.cajitalabs.order_manager.exception.OrderNotFoundException;
import com.cajitalabs.order_manager.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.math.BigDecimal;
import java.util.List;


@Service
@RequiredArgsConstructor
public class OrderService {

    @Autowired
    private OfferService offerService;
    private final OrderRepository orderRepository;

    public OrderResponseDTO createOrder(OrderRequestDTO request) {
        Order order = toEntity(request);
        order.setTotal(calculateTotal(order.getItems()));
        OfferResponseDTO offer=offerService.getOffer(order.getTotal());
        order.setTotal(offer.getFinalTotal());
        Order savedOrder = orderRepository.save(order);
        return toResponseDTO(savedOrder);
    }
    private Order toEntity(OrderRequestDTO dto) {
        String[] parts = dto.getCustomerName().split(" ");
        Order order=new Order();
        order.setCustomerFirstName(parts[0]);
        order.setCustomerLastName(parts.length>1?parts[1]:"");
        order.setStatus("CREATED");
        List<OrderItem> items = dto.getItems().stream()
                .map(itemDto -> OrderItem.builder()
                        .productName(itemDto.getProductName())
                        .price(itemDto.getPrice())
                        .quantity(itemDto.getQuantity())
                        .build())
                .toList();
        items.forEach(order::addItem);
        return order;
    }
    private OrderResponseDTO toResponseDTO(Order order) {
        List<OrderItemResponseDTO> items = order.getItems().stream()
                .map(item -> new OrderItemResponseDTO(
                        item.getProductName(),
                        item.getPrice(),
                        item.getQuantity()
                ))
                .toList();
        return new OrderResponseDTO(
                order.getId(),
                order.getCustomerFirstName(),
                order.getTotal(),
                order.getStatus(),
                items
        );
    }
    public void deleteById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        orderRepository.delete(order);
    }
    public OrderResponseDTO getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        return toResponseDTO(order);
    }

    public List<OrderResponseDTO> listOrders() {
        return orderRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }
    private BigDecimal calculateTotal(List<OrderItem> items) {
        return items.stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}

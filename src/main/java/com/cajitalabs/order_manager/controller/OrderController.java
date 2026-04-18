package com.cajitalabs.order_manager.controller;

import com.cajitalabs.order_manager.dto.OrderRequestDTO;
import com.cajitalabs.order_manager.dto.OrderResponseDTO;
import com.cajitalabs.order_manager.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponseDTO> create(@Valid @RequestBody OrderRequestDTO orderRequestDTO) {
        OrderResponseDTO responseDTO=orderService.createOrder(orderRequestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    public List<OrderResponseDTO> listOrders() {
        return orderService.listOrders();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable long id) {
        orderService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

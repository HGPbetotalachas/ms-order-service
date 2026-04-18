package com.cajitalabs.order_manager.exception;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long id) {
        super("Order not found with id "+id);
    }
}

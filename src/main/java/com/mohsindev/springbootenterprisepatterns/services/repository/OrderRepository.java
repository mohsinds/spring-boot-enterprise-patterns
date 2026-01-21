package com.mohsindev.springbootenterprisepatterns.services.repository;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for order data access.
 * Repository pattern: abstracts data access layer.
 * Follows Dependency Inversion Principle (DIP).
 */
public interface OrderRepository {
    /**
     * Save an order.
     */
    Order save(Order order);
    
    /**
     * Find order by ID.
     */
    Optional<Order> findById(String orderId);
    
    /**
     * Find all orders.
     */
    List<Order> findAll();
    
    /**
     * Find orders by account ID.
     */
    List<Order> findByAccountId(String accountId);
    
    /**
     * Delete an order.
     */
    void delete(String orderId);
}
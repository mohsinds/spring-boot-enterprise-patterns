package com.mohsindev.springbootenterprisepatterns.services.repository.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.services.repository.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory implementation of OrderRepository.
 * 
 * USE CASE: Data Access Abstraction
 * - Abstract data access layer
 * - Enable testing with in-memory implementation
 * - Easy to swap with database implementation
 * - Follows Repository pattern
 * 
 * SOLID Principles:
 * - Single Responsibility: Handles data access only
 * - Dependency Inversion: Implements repository abstraction
 * 
 * NOTE: In production, this would be replaced with JPA/Hibernate implementation.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Repository
public class InMemoryOrderRepository implements OrderRepository {
    
    private final Map<String, Order> orders = new ConcurrentHashMap<>();
    
    @Override
    public Order save(Order order) {
        if (order.getOrderId() == null) {
            order.setOrderId("ORD-" + System.currentTimeMillis());
        }
        orders.put(order.getOrderId(), order);
        log.debug("Order saved: {}", order.getOrderId());
        return order;
    }
    
    @Override
    public Optional<Order> findById(String orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }
    
    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }
    
    @Override
    public List<Order> findByAccountId(String accountId) {
        return orders.values().stream()
                .filter(order -> accountId.equals(order.getAccountId()))
                .toList();
    }
    
    @Override
    public void delete(String orderId) {
        orders.remove(orderId);
        log.debug("Order deleted: {}", orderId);
    }
}
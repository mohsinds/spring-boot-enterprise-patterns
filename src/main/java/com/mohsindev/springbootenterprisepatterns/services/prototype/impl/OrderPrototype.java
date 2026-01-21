package com.mohsindev.springbootenterprisepatterns.services.prototype.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.services.prototype.CloneableOrder;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Prototype implementation for cloning orders.
 * 
 * USE CASE: Order Snapshots and Backtesting
 * - Create order snapshots for audit
 * - Clone orders for backtesting
 * - Deep copy for state preservation
 * - Template-based order creation
 * 
 * SOLID Principles:
 * - Single Responsibility: Handles cloning only
 * - Open/Closed: Can extend cloning behavior
 * 
 * @author Enterprise Design Patterns Team
 */
@RequiredArgsConstructor
public class OrderPrototype implements CloneableOrder {
    
    private final Order order;
    
    @Override
    public Order clone() {
        // Deep copy of order
        return Order.builder()
                .orderId(UUID.randomUUID().toString()) // New ID for clone
                .accountId(order.getAccountId())
                .symbol(order.getSymbol())
                .side(order.getSide())
                .quantity(order.getQuantity())
                .price(order.getPrice())
                .status(order.getStatus())
                .createdAt(LocalDateTime.now()) // New timestamp
                .updatedAt(order.getUpdatedAt())
                .rowVersion(0L) // Reset version
                .build();
    }
    
    @Override
    public Order createSnapshot() {
        // Create snapshot with original ID preserved
        return Order.builder()
                .orderId(order.getOrderId() + "-SNAPSHOT-" + System.currentTimeMillis())
                .accountId(order.getAccountId())
                .symbol(order.getSymbol())
                .side(order.getSide())
                .quantity(order.getQuantity())
                .price(order.getPrice())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .updatedAt(LocalDateTime.now())
                .rowVersion(order.getRowVersion())
                .build();
    }
}
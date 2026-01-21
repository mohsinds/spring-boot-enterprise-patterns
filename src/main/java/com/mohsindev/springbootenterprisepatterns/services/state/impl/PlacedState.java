package com.mohsindev.springbootenterprisepatterns.services.state.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.state.OrderState;
import lombok.extern.slf4j.Slf4j;

/**
 * Placed state implementation.
 * 
 * USE CASE: Order Lifecycle Management
 * - Encapsulates state-specific behavior
 * - Validates state transitions
 * - Prevents invalid operations
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
public class PlacedState implements OrderState {
    
    @Override
    public void place(Order order) {
        throw new IllegalStateException("Order is already placed");
    }
    
    @Override
    public void cancel(Order order) {
        log.info("Order {} cancelled from placed state", order.getOrderId());
        order.setStatus(OrderStatus.CANCELLED);
    }
    
    @Override
    public void fill(Order order) {
        log.info("Order {} filled", order.getOrderId());
        order.setStatus(OrderStatus.FILLED);
    }
    
    @Override
    public String getStateName() {
        return "PLACED";
    }
}
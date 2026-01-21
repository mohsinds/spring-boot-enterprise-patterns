package com.mohsindev.springbootenterprisepatterns.services.state.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.state.OrderState;
import lombok.extern.slf4j.Slf4j;

/**
 * Pending state implementation.
 */
@Slf4j
public class PendingState implements OrderState {
    
    @Override
    public void place(Order order) {
        log.info("Order {} placed", order.getOrderId());
        order.setStatus(OrderStatus.PLACED);
    }
    
    @Override
    public void cancel(Order order) {
        log.info("Order {} cancelled", order.getOrderId());
        order.setStatus(OrderStatus.CANCELLED);
    }
    
    @Override
    public void fill(Order order) {
        throw new IllegalStateException("Cannot fill a pending order");
    }
    
    @Override
    public String getStateName() {
        return "PENDING";
    }
}
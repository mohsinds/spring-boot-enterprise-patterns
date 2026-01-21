package com.mohsindev.springbootenterprisepatterns.services.facade;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;

/**
 * Facade for trading subsystem.
 * Facade pattern: provides simplified interface to complex subsystem.
 */
public interface TradingServiceFacade {
    /**
     * Place an order (simplified interface that handles validation, risk, repository, events).
     */
    Order placeOrder(Order order);
    
    /**
     * Get order by ID.
     */
    Order getOrder(String orderId);
}
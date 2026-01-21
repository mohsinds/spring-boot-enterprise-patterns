package com.mohsindev.springbootenterprisepatterns.services.mediator;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;

/**
 * Mediator interface for coordinating components.
 * Mediator pattern: reduces many-to-many dependencies between components.
 */
public interface IMediator {
    /**
     * Place an order (coordinates validation, risk check, repository, events).
     */
    void placeOrder(Order order);
    
    /**
     * Cancel an order.
     */
    void cancelOrder(String orderId);
}
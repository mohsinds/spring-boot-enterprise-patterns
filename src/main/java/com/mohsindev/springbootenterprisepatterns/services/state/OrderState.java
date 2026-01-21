package com.mohsindev.springbootenterprisepatterns.services.state;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;

/**
 * State interface for order state machine.
 * State pattern: encapsulates state-specific behavior and transitions.
 */
public interface OrderState {
    /**
     * Place the order.
     */
    void place(Order order);
    
    /**
     * Cancel the order.
     */
    void cancel(Order order);
    
    /**
     * Fill the order.
     */
    void fill(Order order);
    
    /**
     * Get state name.
     */
    String getStateName();
}
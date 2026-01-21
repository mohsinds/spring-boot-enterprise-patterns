package com.mohsindev.springbootenterprisepatterns.services.state;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.state.impl.PendingState;
import com.mohsindev.springbootenterprisepatterns.services.state.impl.PlacedState;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Context that maintains current state and delegates to state objects.
 * 
 * USE CASE: Order State Machine
 * - Manage order lifecycle states
 * - Validate state transitions
 * - Encapsulate state-specific behavior
 * 
 * SOLID Principles:
 * - Single Responsibility: Manages state transitions
 * - Open/Closed: Add new states without modifying context
 * - Dependency Inversion: Depends on OrderState abstraction
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
public class OrderStateContext {
    
    private final Map<OrderStatus, OrderState> states = new HashMap<>();
    private OrderState currentState;
    
    public OrderStateContext() {
        states.put(OrderStatus.PENDING, new PendingState());
        states.put(OrderStatus.PLACED, new PlacedState());
        // Add more states as needed
    }
    
    /**
     * Set the current state based on order status.
     */
    public void setState(Order order) {
        currentState = states.get(order.getStatus());
        if (currentState == null) {
            currentState = new PendingState();
        }
        log.debug("State set to: {}", currentState.getStateName());
    }
    
    /**
     * Place the order.
     */
    public void place(Order order) {
        setState(order);
        currentState.place(order);
        setState(order); // Update state after transition
    }
    
    /**
     * Cancel the order.
     */
    public void cancel(Order order) {
        setState(order);
        currentState.cancel(order);
        setState(order); // Update state after transition
    }
    
    /**
     * Fill the order.
     */
    public void fill(Order order) {
        setState(order);
        currentState.fill(order);
        setState(order); // Update state after transition
    }
    
    /**
     * Get current state name.
     */
    public String getCurrentStateName() {
        return currentState != null ? currentState.getStateName() : "UNKNOWN";
    }
}
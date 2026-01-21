package com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.dto.chainofresponsibility.ValidationResult;

/**
 * Handler interface for chain of responsibility pattern.
 * Each handler processes the request or passes it to the next handler.
 */
public interface OrderValidationHandler {
    /**
     * Set the next handler in the chain.
     */
    void setNext(OrderValidationHandler handler);
    
    /**
     * Handle the validation request.
     */
    ValidationResult handle(Order order);
    
    /**
     * Get handler name.
     */
    String getHandlerName();
}
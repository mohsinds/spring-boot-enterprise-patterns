package com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.OrderValidationHandler;
import com.mohsindev.springbootenterprisepatterns.dto.chainofresponsibility.ValidationResult;

/**
 * Abstract base class for validation handlers.
 * Implements chain traversal logic.
 */
public abstract class AbstractValidationHandler implements OrderValidationHandler {
    
    protected OrderValidationHandler next;
    
    @Override
    public void setNext(OrderValidationHandler handler) {
        this.next = handler;
    }
    
    @Override
    public ValidationResult handle(Order order) {
        ValidationResult result = validate(order);
        
        if (!result.getIsValid()) {
            return result; // Stop chain if validation fails
        }
        
        // Continue to next handler if validation passes
        if (next != null) {
            ValidationResult nextResult = next.handle(order);
            // Merge results
            if (!nextResult.getIsValid()) {
                result.setIsValid(false);
                result.getErrors().addAll(nextResult.getErrors());
            }
        }
        
        return result;
    }
    
    /**
     * Perform validation logic. Override in subclasses.
     */
    protected abstract ValidationResult validate(Order order);
}
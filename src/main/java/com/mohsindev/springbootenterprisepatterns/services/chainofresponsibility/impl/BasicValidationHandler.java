package com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.dto.chainofresponsibility.ValidationResult;
import org.springframework.stereotype.Component;

/**
 * Basic validation handler - validates required fields.
 */
@Component
public class BasicValidationHandler extends AbstractValidationHandler {
    
    @Override
    protected ValidationResult validate(Order order) {
        ValidationResult result = ValidationResult.builder().build();
        
        if (order.getAccountId() == null || order.getAccountId().isEmpty()) {
            result.addError("Account ID is required");
        }
        
        if (order.getSymbol() == null || order.getSymbol().isEmpty()) {
            result.addError("Symbol is required");
        }
        
        if (order.getQuantity() == null || order.getQuantity() <= 0) {
            result.addError("Quantity must be greater than zero");
        }
        
        return result;
    }
    
    @Override
    public String getHandlerName() {
        return "BasicValidation";
    }
}
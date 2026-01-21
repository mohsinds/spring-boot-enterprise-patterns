package com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.dto.chainofresponsibility.ValidationResult;
import org.springframework.stereotype.Component;

/**
 * Risk validation handler - validates risk limits.
 */
@Component
public class RiskValidationHandler extends AbstractValidationHandler {
    
    private static final double MAX_ORDER_VALUE = 1000000.0;
    
    @Override
    protected ValidationResult validate(Order order) {
        ValidationResult result = ValidationResult.builder().build();
        
        if (order.getQuantity() != null && order.getPrice() != null) {
            double orderValue = order.getQuantity() * order.getPrice();
            if (orderValue > MAX_ORDER_VALUE) {
                result.addError(String.format("Order value %.2f exceeds maximum allowed %.2f", 
                        orderValue, MAX_ORDER_VALUE));
            }
        }
        
        return result;
    }
    
    @Override
    public String getHandlerName() {
        return "RiskValidation";
    }
}
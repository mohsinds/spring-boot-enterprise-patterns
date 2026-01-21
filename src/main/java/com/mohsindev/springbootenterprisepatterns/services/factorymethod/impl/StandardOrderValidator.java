package com.mohsindev.springbootenterprisepatterns.services.factorymethod.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract.OrderValidator;
import com.mohsindev.springbootenterprisepatterns.dto.factorymethod.ValidationResult;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Standard order validator implementation.
 * Validates standard orders with basic checks.
 */
@Component
public class StandardOrderValidator implements OrderValidator {
    
    private static final double MAX_STANDARD_ORDER_SIZE = 10000.0;
    
    @Override
    public ValidationResult validate(Order order) {
        List<String> errors = new ArrayList<>();
        
        if (order.getAccountId() == null || order.getAccountId().isEmpty()) {
            errors.add("Account ID is required");
        }
        
        if (order.getSymbol() == null || order.getSymbol().isEmpty()) {
            errors.add("Symbol is required");
        }
        
        if (order.getQuantity() == null || order.getQuantity() <= 0) {
            errors.add("Quantity must be greater than zero");
        }
        
        if (order.getPrice() == null || order.getPrice() <= 0) {
            errors.add("Price must be greater than zero");
        }
        
        if (order.getQuantity() != null && order.getQuantity() > MAX_STANDARD_ORDER_SIZE) {
            errors.add(String.format("Standard orders cannot exceed %f shares", MAX_STANDARD_ORDER_SIZE));
        }
        
        return ValidationResult.builder()
                .isValid(errors.isEmpty())
                .errors(errors)
                .build();
    }
    
    @Override
    public String getValidatorType() {
        return "Standard";
    }
}
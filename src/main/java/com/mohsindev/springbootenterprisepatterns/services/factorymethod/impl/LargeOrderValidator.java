package com.mohsindev.springbootenterprisepatterns.services.factorymethod.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract.OrderValidator;
import com.mohsindev.springbootenterprisepatterns.dto.factorymethod.ValidationResult;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Large order validator implementation.
 * Validates large orders with additional compliance checks.
 */
@Component
public class LargeOrderValidator implements OrderValidator {
    
    private static final double LARGE_ORDER_THRESHOLD = 10000.0;
    private static final double MAX_ORDER_SIZE = 1000000.0;
    
    @Override
    public ValidationResult validate(Order order) {
        List<String> errors = new ArrayList<>();
        
        // Basic validation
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
        
        // Large order specific validations
        if (order.getQuantity() != null && order.getQuantity() < LARGE_ORDER_THRESHOLD) {
            errors.add(String.format("Large order validator requires quantity >= %f", LARGE_ORDER_THRESHOLD));
        }
        
        if (order.getQuantity() != null && order.getQuantity() > MAX_ORDER_SIZE) {
            errors.add(String.format("Orders cannot exceed %f shares", MAX_ORDER_SIZE));
        }
        
        // Compliance check for large orders
        if (order.getAccountId() != null && !order.getAccountId().startsWith("INST-")) {
            errors.add("Large orders require institutional account (must start with 'INST-')");
        }
        
        return ValidationResult.builder()
                .isValid(errors.isEmpty())
                .errors(errors)
                .build();
    }
    
    @Override
    public String getValidatorType() {
        return "Large";
    }
}
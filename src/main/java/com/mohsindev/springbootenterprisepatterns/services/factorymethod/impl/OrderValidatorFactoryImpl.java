package com.mohsindev.springbootenterprisepatterns.services.factorymethod.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract.OrderValidator;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract.OrderValidatorFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Factory implementation for creating order validators.
 * Factory Method pattern: selects appropriate validator based on order characteristics.
 * Follows Open/Closed Principle (OCP) - open for extension (new validators), closed for modification.
 */
@Component
@RequiredArgsConstructor
public class OrderValidatorFactoryImpl implements OrderValidatorFactory {
    
    private static final double LARGE_ORDER_THRESHOLD = 10000.0;
    
    private final StandardOrderValidator standardValidator;
    private final LargeOrderValidator largeValidator;
    
    @Override
    public OrderValidator createValidator(Order order) {
        // Factory logic: choose validator based on order characteristics
        if (order.getQuantity() != null && order.getQuantity() >= LARGE_ORDER_THRESHOLD) {
            return largeValidator;
        }
        return standardValidator;
    }
}
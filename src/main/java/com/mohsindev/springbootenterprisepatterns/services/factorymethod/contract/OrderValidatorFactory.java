package com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;

/**
 * Factory interface for creating order validators.
 * Factory Method pattern: encapsulates validator creation logic.
 * Follows Dependency Inversion Principle (DIP) - depends on abstraction.
 */
public interface OrderValidatorFactory {
    /**
     * Create a validator based on order characteristics.
     */
    OrderValidator createValidator(Order order);
}
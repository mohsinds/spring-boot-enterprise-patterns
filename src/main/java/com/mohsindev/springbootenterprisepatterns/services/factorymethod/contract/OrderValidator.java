package com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.dto.factorymethod.ValidationResult;

/**
 * Order validator interface.
 * Factory Method pattern: different validators created based on order type/context.
 */
public interface OrderValidator {
    /**
     * Validate an order.
     */
    ValidationResult validate(Order order);
    
    /**
     * Get validator type name.
     */
    String getValidatorType();
}
package com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.dto.chainofresponsibility.ValidationResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 * Account validation handler - validates account status and permissions.
 * 
 * USE CASE: Order Validation Pipeline
 * - Sequential validation steps
 * - Each handler processes or passes to next
 * - Early termination on failure
 * - Composable validation rules
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
public class AccountValidationHandler extends AbstractValidationHandler {
    
    private static final Set<String> ACTIVE_ACCOUNTS = Set.of("ACC-001", "ACC-002", "INST-001");
    
    @Override
    protected ValidationResult validate(Order order) {
        ValidationResult result = ValidationResult.builder().build();
        
        if (order.getAccountId() == null || order.getAccountId().isEmpty()) {
            result.addError("Account ID is required");
            return result;
        }
        
        if (!ACTIVE_ACCOUNTS.contains(order.getAccountId())) {
            result.addError("Account is not active or does not exist: " + order.getAccountId());
        }
        
        return result;
    }
    
    @Override
    public String getHandlerName() {
        return "AccountValidation";
    }
}
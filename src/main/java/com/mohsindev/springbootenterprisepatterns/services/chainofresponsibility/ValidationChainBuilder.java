package com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility;

import com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.impl.AccountValidationHandler;
import com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.impl.BasicValidationHandler;
import com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.impl.RiskValidationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Builder for creating validation chains.
 * 
 * USE CASE: Flexible validation pipeline construction
 * - Build chains dynamically
 * - Reorder handlers
 * - Add/remove validation steps
 * 
 * @author Enterprise Design Patterns Team
 */
@Component
@RequiredArgsConstructor
public class ValidationChainBuilder {
    
    private final BasicValidationHandler basicHandler;
    private final RiskValidationHandler riskHandler;
    private final AccountValidationHandler accountHandler;
    
    /**
     * Build a complete validation chain.
     * 
     * @return Head of the validation chain
     */
    public OrderValidationHandler buildChain() {
        basicHandler.setNext(accountHandler);
        accountHandler.setNext(riskHandler);
        return basicHandler;
    }
    
    /**
     * Build a minimal validation chain (basic only).
     * 
     * @return Head of the validation chain
     */
    public OrderValidationHandler buildMinimalChain() {
        return basicHandler;
    }
}
package com.mohsindev.springbootenterprisepatterns.service.strategy;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;

/**
 * Strategy Interface - Defines the contract for payment processing algorithms.
 * Follows Strategy Pattern and Dependency Inversion Principle (DIP).
 * Clients depend on this abstraction, not concrete implementations.
 */
public interface PaymentStrategy {
    
    /**
     * Processes a payment using the specific strategy implementation.
     * 
     * @param request Payment request containing amount and payment details
     * @return Payment response with result and transaction details
     */
    PaymentResponse processPayment(PaymentRequest request);
    
    /**
     * Returns the payment method type this strategy handles.
     * Used for strategy selection.
     * 
     * @return Payment method type identifier
     */
    String getPaymentMethod();
}
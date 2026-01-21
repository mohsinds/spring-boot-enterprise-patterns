package com.mohsindev.springbootenterprisepatterns.service.strategy.impl;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.service.strategy.PaymentStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Concrete Strategy - Credit Card Payment Implementation.
 * Follows Open/Closed Principle (OCP) - open for extension, closed for modification.
 * Follows Single Responsibility Principle (SRP) - handles only credit card payments.
 */
@Slf4j
@Component
public class CreditCardPaymentStrategy implements PaymentStrategy {
    
    private static final String PAYMENT_METHOD = "CREDIT_CARD";
    
    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Processing credit card payment for amount: {}", request.getAmount());
        
        // Validate credit card details
        validateCreditCard(request);
        
        // Simulate payment processing
        String transactionId = "CC-" + System.currentTimeMillis();
        
        log.info("Credit card payment processed successfully. Transaction ID: {}", transactionId);
        
        return PaymentResponse.builder()
                .success(true)
                .message("Credit card payment processed successfully")
                .transactionId(transactionId)
                .amount(request.getAmount())
                .paymentMethod(PAYMENT_METHOD)
                .build();
    }
    
    @Override
    public String getPaymentMethod() {
        return PAYMENT_METHOD;
    }
    
    private void validateCreditCard(PaymentRequest request) {
        if (request.getCardNumber() == null || request.getCardNumber().isEmpty()) {
            throw new IllegalArgumentException("Credit card number is required");
        }
        if (request.getCardNumber().length() < 16) {
            throw new IllegalArgumentException("Invalid credit card number");
        }
        if (request.getAmount() <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
    }
}
package com.mohsindev.springbootenterprisepatterns.service.strategy.impl;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.service.strategy.PaymentStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Concrete Strategy - PayPal Payment Implementation.
 * Follows Open/Closed Principle (OCP) - open for extension, closed for modification.
 * Follows Single Responsibility Principle (SRP) - handles only PayPal payments.
 */
@Slf4j
@Component
public class PayPalPaymentStrategy implements PaymentStrategy {
    
    private static final String PAYMENT_METHOD = "PAYPAL";
    
    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Processing PayPal payment for amount: {}", request.getAmount());
        
        // Validate PayPal details
        validatePayPal(request);
        
        // Simulate payment processing
        String transactionId = "PP-" + System.currentTimeMillis();
        
        log.info("PayPal payment processed successfully. Transaction ID: {}", transactionId);
        
        return PaymentResponse.builder()
                .success(true)
                .message("PayPal payment processed successfully")
                .transactionId(transactionId)
                .amount(request.getAmount())
                .paymentMethod(PAYMENT_METHOD)
                .build();
    }
    
    @Override
    public String getPaymentMethod() {
        return PAYMENT_METHOD;
    }
    
    private void validatePayPal(PaymentRequest request) {
        if (request.getEmail() == null || request.getEmail().isEmpty()) {
            throw new IllegalArgumentException("PayPal email is required");
        }
        if (!request.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid PayPal email format");
        }
        if (request.getAmount() <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
    }
}
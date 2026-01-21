package com.mohsindev.springbootenterprisepatterns.service.strategy.impl;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.service.strategy.PaymentStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Concrete Strategy - Bank Transfer Payment Implementation.
 * Follows Open/Closed Principle (OCP) - open for extension, closed for modification.
 * Follows Single Responsibility Principle (SRP) - handles only bank transfer payments.
 */
@Slf4j
@Component
public class BankTransferPaymentStrategy implements PaymentStrategy {
    
    private static final String PAYMENT_METHOD = "BANK_TRANSFER";
    
    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Processing bank transfer payment for amount: {}", request.getAmount());
        
        // Validate bank transfer details
        validateBankTransfer(request);
        
        // Simulate payment processing
        String transactionId = "BT-" + System.currentTimeMillis();
        
        log.info("Bank transfer payment processed successfully. Transaction ID: {}", transactionId);
        
        return PaymentResponse.builder()
                .success(true)
                .message("Bank transfer payment processed successfully")
                .transactionId(transactionId)
                .amount(request.getAmount())
                .paymentMethod(PAYMENT_METHOD)
                .build();
    }
    
    @Override
    public String getPaymentMethod() {
        return PAYMENT_METHOD;
    }
    
    private void validateBankTransfer(PaymentRequest request) {
        if (request.getAccountNumber() == null || request.getAccountNumber().isEmpty()) {
            throw new IllegalArgumentException("Bank account number is required");
        }
        if (request.getRoutingNumber() == null || request.getRoutingNumber().isEmpty()) {
            throw new IllegalArgumentException("Bank routing number is required");
        }
        if (request.getAmount() <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
    }
}
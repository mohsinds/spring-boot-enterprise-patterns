package com.mohsindev.springbootenterprisepatterns.services.decorator.impl;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.services.decorator.PaymentService;
import org.springframework.stereotype.Component;

/**
 * Basic payment service implementation.
 * Core service without decorations.
 */
@Component
public class BasicPaymentService implements PaymentService {
    
    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        return PaymentResponse.builder()
                .success(true)
                .message("Payment processed successfully")
                .transactionId("TXN-" + System.currentTimeMillis())
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .build();
    }
}
package com.mohsindev.springbootenterprisepatterns.services.decorator.impl;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.services.decorator.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Logging decorator for payment service.
 * Adds logging functionality without modifying core service.
 */
@Slf4j
@Component
public class LoggingPaymentServiceDecorator extends PaymentServiceDecorator {
    
    public LoggingPaymentServiceDecorator(PaymentService paymentService) {
        super(paymentService);
    }
    
    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Payment request received: method={}, amount={}", 
                request.getPaymentMethod(), request.getAmount());
        
        PaymentResponse response = super.processPayment(request);
        
        log.info("Payment processed: success={}, transactionId={}", 
                response.getSuccess(), response.getTransactionId());
        
        return response;
    }
}
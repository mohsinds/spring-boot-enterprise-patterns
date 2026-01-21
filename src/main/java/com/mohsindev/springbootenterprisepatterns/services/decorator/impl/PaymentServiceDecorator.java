package com.mohsindev.springbootenterprisepatterns.services.decorator.impl;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.services.decorator.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Base decorator class for payment service.
 * Decorator pattern: adds cross-cutting concerns (logging, metrics, retries).
 */
@Slf4j
@RequiredArgsConstructor
public abstract class PaymentServiceDecorator implements PaymentService {
    
    protected final PaymentService paymentService;
    
    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Processing payment via decorator: {}", getClass().getSimpleName());
        return paymentService.processPayment(request);
    }
}
package com.mohsindev.springbootenterprisepatterns.services.decorator;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;

/**
 * Payment service interface.
 * Decorator pattern: base interface that can be decorated with additional behavior.
 */
public interface PaymentService {
    /**
     * Process a payment.
     */
    PaymentResponse processPayment(PaymentRequest request);
}
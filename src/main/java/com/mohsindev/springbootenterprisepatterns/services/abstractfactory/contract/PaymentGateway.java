package com.mohsindev.springbootenterprisepatterns.services.abstractfactory.contract;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;

/**
 * Payment gateway interface.
 * Abstract Factory pattern: part of a family of related objects.
 */
public interface PaymentGateway {
    /**
     * Process a payment.
     */
    PaymentResponse processPayment(PaymentRequest request);
    
    /**
     * Get gateway name.
     */
    String getGatewayName();
}
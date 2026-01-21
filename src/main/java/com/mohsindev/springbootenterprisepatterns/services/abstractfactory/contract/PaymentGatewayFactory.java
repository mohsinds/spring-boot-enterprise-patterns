package com.mohsindev.springbootenterprisepatterns.services.abstractfactory.contract;

import com.mohsindev.springbootenterprisepatterns.dto.abstractfactory.GatewayConfig;

/**
 * Abstract factory for creating payment gateway families.
 * Abstract Factory pattern: creates families of related objects (payment gateways + their configurations).
 */
public interface PaymentGatewayFactory {
    /**
     * Create a payment gateway.
     */
    PaymentGateway createPaymentGateway();
    
    /**
     * Create gateway-specific configuration.
     */
    GatewayConfig createConfiguration();
    
    /**
     * Get factory type name.
     */
    String getFactoryType();
}
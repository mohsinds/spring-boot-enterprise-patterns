package com.mohsindev.springbootenterprisepatterns.services.abstractfactory.impl;

import com.mohsindev.springbootenterprisepatterns.services.abstractfactory.contract.PaymentGateway;
import com.mohsindev.springbootenterprisepatterns.services.abstractfactory.contract.PaymentGatewayFactory;
import com.mohsindev.springbootenterprisepatterns.dto.abstractfactory.GatewayConfig;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Stripe payment gateway factory.
 * Creates Stripe gateway and its configuration as a family.
 */
@Component
public class StripeGatewayFactory implements PaymentGatewayFactory {
    
    @Override
    public PaymentGateway createPaymentGateway() {
        return new StripeGateway();
    }
    
    @Override
    public GatewayConfig createConfiguration() {
        Map<String, String> settings = new HashMap<>();
        settings.put("apiKey", "sk_test_...");
        settings.put("publishableKey", "pk_test_...");
        settings.put("webhookSecret", "whsec_...");
        settings.put("apiVersion", "2023-10-16");
        
        return GatewayConfig.builder()
                .providerName("Stripe")
                .settings(settings)
                .build();
    }
    
    @Override
    public String getFactoryType() {
        return "Stripe";
    }
    
    private static class StripeGateway implements PaymentGateway {
        @Override
        public com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse processPayment(
                com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest request) {
            return com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse.builder()
                    .success(true)
                    .message("Payment processed via Stripe")
                    .transactionId("stripe_" + System.currentTimeMillis())
                    .amount(request.getAmount())
                    .paymentMethod("STRIPE")
                    .build();
        }
        
        @Override
        public String getGatewayName() {
            return "Stripe";
        }
    }
}
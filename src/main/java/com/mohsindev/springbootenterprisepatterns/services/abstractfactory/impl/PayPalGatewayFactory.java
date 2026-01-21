package com.mohsindev.springbootenterprisepatterns.services.abstractfactory.impl;

import com.mohsindev.springbootenterprisepatterns.services.abstractfactory.contract.PaymentGateway;
import com.mohsindev.springbootenterprisepatterns.services.abstractfactory.contract.PaymentGatewayFactory;
import com.mohsindev.springbootenterprisepatterns.dto.abstractfactory.GatewayConfig;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * PayPal payment gateway factory.
 * Creates PayPal gateway and its configuration as a family.
 */
@Component
public class PayPalGatewayFactory implements PaymentGatewayFactory {
    
    @Override
    public PaymentGateway createPaymentGateway() {
        return new PayPalGateway();
    }
    
    @Override
    public GatewayConfig createConfiguration() {
        Map<String, String> settings = new HashMap<>();
        settings.put("clientId", "PayPalClientId_...");
        settings.put("clientSecret", "PayPalSecret_...");
        settings.put("mode", "sandbox");
        settings.put("returnUrl", "https://example.com/return");
        
        return GatewayConfig.builder()
                .providerName("PayPal")
                .settings(settings)
                .build();
    }
    
    @Override
    public String getFactoryType() {
        return "PayPal";
    }
    
    private static class PayPalGateway implements PaymentGateway {
        @Override
        public com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse processPayment(
                com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest request) {
            return com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse.builder()
                    .success(true)
                    .message("Payment processed via PayPal")
                    .transactionId("paypal_" + System.currentTimeMillis())
                    .amount(request.getAmount())
                    .paymentMethod("PAYPAL")
                    .build();
        }
        
        @Override
        public String getGatewayName() {
            return "PayPal";
        }
    }
}
package com.mohsindev.springbootenterprisepatterns.services.decorator.impl;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.decorator.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Component;

/**
 * Metrics decorator for payment service.
 * Adds metrics tracking without modifying core service.
 * 
 * USE CASE: Cross-cutting concerns
 * - Track payment processing metrics
 * - Monitor performance
 * - Business intelligence
 * 
 * SOLID Principles:
 * - Single Responsibility: Handles metrics only
 * - Open/Closed: Extends behavior without modification
 * - Dependency Inversion: Depends on PaymentService abstraction
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@ConditionalOnBean(MetricsService.class)
public class MetricsPaymentServiceDecorator extends PaymentServiceDecorator {
    
    private final MetricsService metricsService;
    
    public MetricsPaymentServiceDecorator(PaymentService paymentService, MetricsService metricsService) {
        super(paymentService);
        this.metricsService = metricsService;
    }
    
    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        long startTime = System.currentTimeMillis();
        try {
            PaymentResponse response = super.processPayment(request);
            
            long duration = System.currentTimeMillis() - startTime;
            metricsService.recordTimer("payment.processing", duration, 
                    java.util.concurrent.TimeUnit.MILLISECONDS,
                    "method", request.getPaymentMethod(),
                    "status", response.getSuccess() ? "success" : "failure");
            
            metricsService.incrementCounter("payment.count",
                    "method", request.getPaymentMethod(),
                    "status", response.getSuccess() ? "success" : "failure");
            
            return response;
        } catch (Exception e) {
            long duration = System.currentTimeMillis() - startTime;
            metricsService.recordTimer("payment.processing", duration, 
                    java.util.concurrent.TimeUnit.MILLISECONDS,
                    "method", request.getPaymentMethod(),
                    "status", "error");
            throw e;
        }
    }
}
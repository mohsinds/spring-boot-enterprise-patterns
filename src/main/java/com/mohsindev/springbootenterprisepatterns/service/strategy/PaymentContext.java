package com.mohsindev.springbootenterprisepatterns.service.strategy;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Context class that uses the Strategy pattern.
 * Follows Dependency Inversion Principle (DIP) - depends on PaymentStrategy abstraction.
 * Follows Single Responsibility Principle (SRP) - responsible for strategy selection and delegation.
 * Follows Open/Closed Principle (OCP) - open for new strategies without modification.
 */
@Service
public class PaymentContext {
    
    // Map of strategies keyed by payment method
    private final Map<String, PaymentStrategy> strategies;
    
    /**
     * Constructor that injects all PaymentStrategy implementations.
     * Spring automatically provides all beans implementing PaymentStrategy.
     * Follows Dependency Inversion Principle (DIP) - depends on abstraction.
     * Follows Interface Segregation Principle (ISP) - uses the minimal interface.
     * 
     * @param strategyList List of all payment strategy implementations
     */
    public PaymentContext(List<PaymentStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(
                    PaymentStrategy::getPaymentMethod,
                    Function.identity()
                ));
    }
    
    /**
     * Processes payment using the appropriate strategy based on payment method.
     * 
     * @param request Payment request containing payment method and details
     * @return Payment response with result
     * @throws IllegalArgumentException if payment method is not supported
     */
    public PaymentResponse executePayment(PaymentRequest request) {
        String paymentMethod = request.getPaymentMethod().toUpperCase();
        
        PaymentStrategy strategy = strategies.get(paymentMethod);
        if (strategy == null) {
            throw new IllegalArgumentException(
                String.format("Payment method '%s' is not supported. Available methods: %s", 
                    paymentMethod, strategies.keySet())
            );
        }
        
        return strategy.processPayment(request);
    }
    
    /**
     * Returns list of available payment methods.
     * 
     * @return List of supported payment method names
     */
    public List<String> getAvailablePaymentMethods() {
        return strategies.keySet().stream().sorted().toList();
    }
}
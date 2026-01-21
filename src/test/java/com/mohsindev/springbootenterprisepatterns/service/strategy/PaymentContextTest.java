package com.mohsindev.springbootenterprisepatterns.service.strategy;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.service.strategy.impl.BankTransferPaymentStrategy;
import com.mohsindev.springbootenterprisepatterns.service.strategy.impl.CreditCardPaymentStrategy;
import com.mohsindev.springbootenterprisepatterns.service.strategy.impl.PayPalPaymentStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for PaymentContext (Strategy pattern).
 * Tests strategy selection and execution.
 * 
 * @author Enterprise Design Patterns Team
 */
class PaymentContextTest {
    
    private PaymentContext paymentContext;
    
    @BeforeEach
    void setUp() {
        List<PaymentStrategy> strategies = List.of(
                new CreditCardPaymentStrategy(),
                new PayPalPaymentStrategy(),
                new BankTransferPaymentStrategy()
        );
        paymentContext = new PaymentContext(strategies);
    }
    
    @Test
    void testCreditCardPayment() {
        PaymentRequest request = PaymentRequest.builder()
                .paymentMethod("CREDIT_CARD")
                .amount(100.0)
                .cardNumber("1234567890123456")
                .build();
        
        PaymentResponse response = paymentContext.executePayment(request);
        
        assertTrue(response.getSuccess());
        assertEquals("CREDIT_CARD", response.getPaymentMethod());
    }
    
    @Test
    void testPayPalPayment() {
        PaymentRequest request = PaymentRequest.builder()
                .paymentMethod("PAYPAL")
                .amount(100.0)
                .email("test@example.com")
                .build();
        
        PaymentResponse response = paymentContext.executePayment(request);
        
        assertTrue(response.getSuccess());
        assertEquals("PAYPAL", response.getPaymentMethod());
    }
    
    @Test
    void testUnsupportedPaymentMethod() {
        PaymentRequest request = PaymentRequest.builder()
                .paymentMethod("UNSUPPORTED")
                .amount(100.0)
                .build();
        
        assertThrows(IllegalArgumentException.class, () -> {
            paymentContext.executePayment(request);
        });
    }
    
    @Test
    void testGetAvailablePaymentMethods() {
        List<String> methods = paymentContext.getAvailablePaymentMethods();
        
        assertNotNull(methods);
        assertTrue(methods.contains("CREDIT_CARD"));
        assertTrue(methods.contains("PAYPAL"));
        assertTrue(methods.contains("BANK_TRANSFER"));
    }
}
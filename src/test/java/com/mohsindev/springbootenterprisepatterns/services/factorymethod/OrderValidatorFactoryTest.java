package com.mohsindev.springbootenterprisepatterns.services.factorymethod;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract.OrderValidator;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract.OrderValidatorFactory;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.impl.LargeOrderValidator;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.impl.OrderValidatorFactoryImpl;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.impl.StandardOrderValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for OrderValidatorFactory.
 * Tests factory method pattern implementation.
 * 
 * @author Enterprise Design Patterns Team
 */
@ExtendWith(MockitoExtension.class)
class OrderValidatorFactoryTest {
    
    @Mock
    private StandardOrderValidator standardValidator;
    
    @Mock
    private LargeOrderValidator largeValidator;
    
    @InjectMocks
    private OrderValidatorFactoryImpl factory;
    
    private OrderValidatorFactory orderValidatorFactory;
    
    @BeforeEach
    void setUp() {
        orderValidatorFactory = new OrderValidatorFactoryImpl(
                new StandardOrderValidator(),
                new LargeOrderValidator()
        );
    }
    
    @Test
    void testCreateStandardValidator() {
        Order order = Order.builder()
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        OrderValidator validator = orderValidatorFactory.createValidator(order);
        
        assertNotNull(validator);
        assertEquals("Standard", validator.getValidatorType());
    }
    
    @Test
    void testCreateLargeValidator() {
        Order order = Order.builder()
                .accountId("INST-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(50000.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        OrderValidator validator = orderValidatorFactory.createValidator(order);
        
        assertNotNull(validator);
        assertEquals("Large", validator.getValidatorType());
    }
}
package com.mohsindev.springbootenterprisepatterns.application;

import com.mohsindev.springbootenterprisepatterns.domain.model.*;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.domain.ports.*;
import com.mohsindev.springbootenterprisepatterns.dto.order.CreateOrderRequest;
import com.mohsindev.springbootenterprisepatterns.dto.order.OrderItemRequest;
import com.mohsindev.springbootenterprisepatterns.dto.order.UpdateOrderRequest;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MessageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    
    @Mock
    private OrderRepositoryPort orderRepository;
    
    @Mock
    private AuditRepositoryPort auditRepository;
    
    @Mock
    private TenantRepositoryPort tenantRepository;
    
    @Mock
    private UserRepositoryPort userRepository;
    
    @Mock
    private TokenClaimsPort tokenClaims;
    
    @Mock
    private MessageService messageService;
    
    @Mock
    private CorrelationIdService correlationIdService;
    
    @InjectMocks
    private OrderService orderService;
    
    private Long tenantId = 1L;
    private Long userId = 1L;
    private Tenant tenant;
    private User user;
    
    @BeforeEach
    void setUp() {
        tenant = Tenant.builder()
                .id(tenantId)
                .name("Test Tenant")
                .status(Tenant.TenantStatus.ACTIVE)
                .build();
        
        user = User.builder()
                .id(userId)
                .tenantId(tenantId)
                .email("test@example.com")
                .enabled(true)
                .build();
        
        when(tokenClaims.getTenantId()).thenReturn(Optional.of(tenantId));
        when(tokenClaims.getUserId()).thenReturn(Optional.of(userId));
        when(tenantRepository.findByIdAndStatus(eq(tenantId), eq(Tenant.TenantStatus.ACTIVE)))
                .thenReturn(Optional.of(tenant));
        when(userRepository.findByIdAndEnabled(eq(userId), eq(tenantId), eq(true)))
                .thenReturn(Optional.of(user));
        when(messageService.getMessage(anyString())).thenReturn("Test message");
        when(messageService.getMessage(anyString(), any())).thenReturn("Test message");
        when(correlationIdService.getCurrentCorrelationId()).thenReturn("test-correlation-id");
        when(correlationIdService.getCurrentIp()).thenReturn("127.0.0.1");
        when(correlationIdService.getCurrentUserAgent()).thenReturn("test-agent");
    }
    
    @Test
    void testCreateOrder_Success() {
        // Given
        CreateOrderRequest request = CreateOrderRequest.builder()
                .items(Arrays.asList(
                        OrderItemRequest.builder()
                                .sku("SKU001")
                                .quantity(2)
                                .price(new BigDecimal("10.00"))
                                .build()
                ))
                .build();
        
        Order savedOrder = Order.builder()
                .id(1L)
                .tenantId(tenantId)
                .userId(userId)
                .status(OrderStatus.PENDING)
                .total(new BigDecimal("20.00"))
                .build();
        
        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);
        when(auditRepository.findOrderSnapshotsByOrderId(anyLong(), anyLong()))
                .thenReturn(List.of());
        
        // When
        Order result = orderService.createOrder(request);
        
        // Then
        assertNotNull(result);
        assertEquals(tenantId, result.getTenantId());
        assertEquals(userId, result.getUserId());
        verify(orderRepository, times(1)).save(any(Order.class));
        verify(auditRepository, times(1)).saveAuditEvent(any(AuditEvent.class));
        verify(auditRepository, times(1)).saveOrderSnapshot(any(OrderSnapshot.class));
    }
    
    @Test
    void testCreateOrder_TenantNotFound() {
        // Given
        when(tokenClaims.getTenantId()).thenReturn(Optional.empty());
        CreateOrderRequest request = CreateOrderRequest.builder()
                .items(Arrays.asList(OrderItemRequest.builder()
                        .sku("SKU001")
                        .quantity(1)
                        .price(new BigDecimal("10.00"))
                        .build()))
                .build();
        
        // When/Then
        assertThrows(IllegalStateException.class, () -> orderService.createOrder(request));
    }
    
    @Test
    void testUpdateOrder_Success() {
        // Given
        Long orderId = 1L;
        Order existingOrder = Order.builder()
                .id(orderId)
                .tenantId(tenantId)
                .userId(userId)
                .status(OrderStatus.PENDING)
                .total(new BigDecimal("20.00"))
                .build();
        
        UpdateOrderRequest request = UpdateOrderRequest.builder()
                .status(OrderStatus.VALIDATED)
                .build();
        
        when(orderRepository.findById(eq(orderId), eq(tenantId)))
                .thenReturn(Optional.of(existingOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(existingOrder);
        when(auditRepository.findOrderSnapshotsByOrderId(eq(tenantId), eq(orderId)))
                .thenReturn(List.of());
        
        // When
        Order result = orderService.updateOrder(orderId, request);
        
        // Then
        assertNotNull(result);
        verify(orderRepository, times(1)).save(any(Order.class));
        verify(auditRepository, times(1)).saveAuditEvent(any(AuditEvent.class));
    }
    
    @Test
    void testGetOrder_Success() {
        // Given
        Long orderId = 1L;
        Order order = Order.builder()
                .id(orderId)
                .tenantId(tenantId)
                .userId(userId)
                .status(OrderStatus.PENDING)
                .build();
        
        when(orderRepository.findById(eq(orderId), eq(tenantId)))
                .thenReturn(Optional.of(order));
        
        // When
        Order result = orderService.getOrder(orderId);
        
        // Then
        assertNotNull(result);
        assertEquals(orderId, result.getId());
    }
    
    @Test
    void testSearchOrders_ByStatus() {
        // Given
        OrderStatus status = OrderStatus.PENDING;
        List<Order> orders = Arrays.asList(
                Order.builder().id(1L).tenantId(tenantId).status(status).build()
        );
        
        when(orderRepository.findByTenantIdAndStatus(eq(tenantId), eq(status)))
                .thenReturn(orders);
        
        // When
        List<Order> result = orderService.searchOrders(status, null, null);
        
        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
    }
}

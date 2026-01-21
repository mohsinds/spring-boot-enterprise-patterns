package com.mohsindev.springbootenterprisepatterns.application;

import com.mohsindev.springbootenterprisepatterns.domain.model.*;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.domain.ports.*;
import com.mohsindev.springbootenterprisepatterns.dto.order.CreateOrderRequest;
import com.mohsindev.springbootenterprisepatterns.dto.order.UpdateOrderRequest;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Application service for Order operations.
 * Orchestrates business logic and coordinates between repositories.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class OrderService {
    
    private final OrderRepositoryPort orderRepository;
    private final AuditRepositoryPort auditRepository;
    private final TenantRepositoryPort tenantRepository;
    private final UserRepositoryPort userRepository;
    private final TokenClaimsPort tokenClaims;
    private final MessageService messageService;
    private final CorrelationIdService correlationIdService;
    
    /**
     * Create a new order with audit trail and snapshot.
     */
    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        Long tenantId = tokenClaims.getTenantId()
                .orElseThrow(() -> new IllegalStateException(messageService.getMessage("error.tenant.not.found")));
        Long userId = tokenClaims.getUserId()
                .orElseThrow(() -> new IllegalStateException(messageService.getMessage("error.user.not.found")));
        
        // Validate tenant is active
        tenantRepository.findByIdAndStatus(tenantId, Tenant.TenantStatus.ACTIVE)
                .orElseThrow(() -> new IllegalStateException(messageService.getMessage("error.tenant.inactive")));
        
        // Validate user is enabled
        userRepository.findByIdAndEnabled(userId, tenantId, true)
                .orElseThrow(() -> new IllegalStateException(messageService.getMessage("error.user.disabled")));
        
        // Create order
        Order order = Order.builder()
                .tenantId(tenantId)
                .userId(userId)
                .status(OrderStatus.PENDING)
                .total(java.math.BigDecimal.ZERO)
                .build();
        
        // Add items
        List<OrderItem> items = request.getItems().stream()
                .map(itemRequest -> OrderItem.builder()
                        .orderId(order.getId())
                        .sku(itemRequest.getSku())
                        .quantity(itemRequest.getQuantity())
                        .price(itemRequest.getPrice())
                        .build())
                .collect(Collectors.toList());
        order.setItems(items);
        order.calculateTotal();
        
        // Save order
        Order savedOrder = orderRepository.save(order);
        
        // Create audit event
        createAuditEvent(savedOrder, "CREATE", null, toMap(savedOrder));
        
        // Create snapshot
        createOrderSnapshot(savedOrder, 1);
        
        log.info("Order created: id={}, tenantId={}, userId={}", savedOrder.getId(), tenantId, userId);
        return savedOrder;
    }
    
    /**
     * Update an existing order.
     */
    @Transactional
    public Order updateOrder(Long orderId, UpdateOrderRequest request) {
        Long tenantId = tokenClaims.getTenantId()
                .orElseThrow(() -> new IllegalStateException(messageService.getMessage("error.tenant.not.found")));
        
        // Find existing order
        Order existingOrder = orderRepository.findById(orderId, tenantId)
                .orElseThrow(() -> new IllegalArgumentException(
                        messageService.getMessage("error.order.not.found", new Object[]{orderId})));
        
        Map<String, Object> beforeState = toMap(existingOrder);
        
        // Update status if provided
        if (request.getStatus() != null) {
            existingOrder.setStatus(request.getStatus());
        }
        
        // Update items if provided
        if (request.getItems() != null && !request.getItems().isEmpty()) {
            existingOrder.getItems().clear();
            List<OrderItem> newItems = request.getItems().stream()
                    .map(itemRequest -> OrderItem.builder()
                            .orderId(existingOrder.getId())
                            .sku(itemRequest.getSku())
                            .quantity(itemRequest.getQuantity())
                            .price(itemRequest.getPrice())
                            .build())
                    .collect(Collectors.toList());
            existingOrder.setItems(newItems);
        }
        
        existingOrder.calculateTotal();
        
        // Save updated order
        Order updatedOrder = orderRepository.save(existingOrder);
        
        // Create audit event
        createAuditEvent(updatedOrder, "UPDATE", beforeState, toMap(updatedOrder));
        
        // Create snapshot
        List<OrderSnapshot> existingSnapshots = auditRepository.findOrderSnapshotsByOrderId(tenantId, orderId);
        int nextVersion = existingSnapshots.isEmpty() ? 1 : existingSnapshots.get(0).getVersion() + 1;
        createOrderSnapshot(updatedOrder, nextVersion);
        
        log.info("Order updated: id={}, tenantId={}", updatedOrder.getId(), tenantId);
        return updatedOrder;
    }
    
    /**
     * Get order by ID.
     */
    public Order getOrder(Long orderId) {
        Long tenantId = tokenClaims.getTenantId()
                .orElseThrow(() -> new IllegalStateException(messageService.getMessage("error.tenant.not.found")));
        
        return orderRepository.findById(orderId, tenantId)
                .orElseThrow(() -> new IllegalArgumentException(
                        messageService.getMessage("error.order.not.found", new Object[]{orderId})));
    }
    
    /**
     * Search orders with filters.
     */
    public List<Order> searchOrders(OrderStatus status, LocalDateTime from, LocalDateTime to) {
        Long tenantId = tokenClaims.getTenantId()
                .orElseThrow(() -> new IllegalStateException(messageService.getMessage("error.tenant.not.found")));
        
        if (status != null) {
            return orderRepository.findByTenantIdAndStatus(tenantId, status);
        } else if (from != null && to != null) {
            return orderRepository.findByTenantIdAndDateRange(tenantId, from, to);
        } else {
            return orderRepository.findByTenantId(tenantId);
        }
    }
    
    private void createAuditEvent(Order order, String action, Map<String, Object> before, Map<String, Object> after) {
        Long tenantId = order.getTenantId();
        Long userId = tokenClaims.getUserId().orElse(null);
        
        AuditEvent auditEvent = AuditEvent.builder()
                .tenantId(tenantId)
                .actorUserId(userId)
                .action(action)
                .entityType("ORDER")
                .entityId(String.valueOf(order.getId()))
                .before(before)
                .after(after)
                .at(LocalDateTime.now())
                .correlationId(correlationIdService.getCurrentCorrelationId())
                .ip(correlationIdService.getCurrentIp())
                .userAgent(correlationIdService.getCurrentUserAgent())
                .build();
        
        auditRepository.saveAuditEvent(auditEvent);
    }
    
    private void createOrderSnapshot(Order order, int version) {
        Map<String, Object> state = new HashMap<>();
        state.put("id", order.getId());
        state.put("status", order.getStatus().name());
        state.put("total", order.getTotal());
        state.put("itemCount", order.getItems().size());
        
        Map<String, Object> payload = toMap(order);
        
        OrderSnapshot snapshot = OrderSnapshot.builder()
                .tenantId(order.getTenantId())
                .orderId(order.getId())
                .version(version)
                .state(state)
                .payload(payload)
                .at(LocalDateTime.now())
                .build();
        
        auditRepository.saveOrderSnapshot(snapshot);
    }
    
    private Map<String, Object> toMap(Order order) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", order.getId());
        map.put("tenantId", order.getTenantId());
        map.put("userId", order.getUserId());
        map.put("status", order.getStatus().name());
        map.put("total", order.getTotal());
        map.put("items", order.getItems().stream()
                .map(item -> {
                    Map<String, Object> itemMap = new HashMap<>();
                    itemMap.put("id", item.getId());
                    itemMap.put("sku", item.getSku());
                    itemMap.put("quantity", item.getQuantity());
                    itemMap.put("price", item.getPrice());
                    return itemMap;
                })
                .collect(Collectors.toList()));
        map.put("createdAt", order.getCreatedAt());
        map.put("updatedAt", order.getUpdatedAt());
        return map;
    }
}

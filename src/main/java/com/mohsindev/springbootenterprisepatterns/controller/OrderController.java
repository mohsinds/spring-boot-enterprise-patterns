package com.mohsindev.springbootenterprisepatterns.controller;

import com.mohsindev.springbootenterprisepatterns.application.AuditService;
import com.mohsindev.springbootenterprisepatterns.application.OrderService;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSnapshot;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.dto.audit.OrderSnapshotResponse;
import com.mohsindev.springbootenterprisepatterns.dto.order.CreateOrderRequest;
import com.mohsindev.springbootenterprisepatterns.dto.order.OrderResponse;
import com.mohsindev.springbootenterprisepatterns.dto.order.UpdateOrderRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * REST controller for Order operations.
 */
@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {
    
    private final OrderService orderService;
    private final AuditService auditService;
    
    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_orders:write')")
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        Order order = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(OrderResponse.from(order));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_orders:write')")
    public ResponseEntity<OrderResponse> updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderRequest request) {
        Order order = orderService.updateOrder(id, request);
        return ResponseEntity.ok(OrderResponse.from(order));
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_orders:read')")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrder(id);
        return ResponseEntity.ok(OrderResponse.from(order));
    }
    
    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_orders:read')")
    public ResponseEntity<List<OrderResponse>> searchOrders(
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        List<Order> orders = orderService.searchOrders(status, from, to);
        List<OrderResponse> responses = orders.stream()
                .map(OrderResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/{id}/snapshots")
    @PreAuthorize("hasAuthority('SCOPE_orders:read')")
    public ResponseEntity<List<OrderSnapshotResponse>> getOrderSnapshots(@PathVariable Long id) {
        List<OrderSnapshot> snapshots = auditService.getOrderSnapshots(id);
        List<OrderSnapshotResponse> responses = snapshots.stream()
                .map(OrderSnapshotResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
}

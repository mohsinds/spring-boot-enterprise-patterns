package com.mohsindev.springbootenterprisepatterns.services.builder;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Builder for constructing Order objects.
 * Builder pattern: allows step-by-step construction of complex objects.
 * Follows Fluent Interface pattern for readable code.
 */
public class OrderBuilder {
    private String accountId;
    private String symbol;
    private OrderSide side;
    private Double quantity;
    private Double price;
    private Double limitPrice;
    
    public OrderBuilder withAccount(String accountId) {
        this.accountId = accountId;
        return this;
    }
    
    public OrderBuilder withSymbol(String symbol) {
        this.symbol = symbol;
        return this;
    }
    
    public OrderBuilder withSide(OrderSide side) {
        this.side = side;
        return this;
    }
    
    public OrderBuilder withQuantity(Double quantity) {
        this.quantity = quantity;
        return this;
    }
    
    public OrderBuilder withPrice(Double price) {
        this.price = price;
        return this;
    }
    
    public OrderBuilder withLimitPrice(Double limitPrice) {
        this.limitPrice = limitPrice;
        return this;
    }
    
    public Order build() {
        return Order.builder()
                .orderId(UUID.randomUUID().toString())
                .accountId(accountId)
                .symbol(symbol)
                .side(side)
                .quantity(quantity)
                .price(price != null ? price : limitPrice)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .rowVersion(0L)
                .build();
    }
    
    public OrderBuilder reset() {
        this.accountId = null;
        this.symbol = null;
        this.side = null;
        this.quantity = null;
        this.price = null;
        this.limitPrice = null;
        return this;
    }
    
    public static OrderBuilder builder() {
        return new OrderBuilder();
    }
}
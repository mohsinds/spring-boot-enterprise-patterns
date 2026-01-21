package com.mohsindev.springbootenterprisepatterns.services.command.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.services.command.Command;
import com.mohsindev.springbootenterprisepatterns.dto.command.CommandResult;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

/**
 * Command to place an order.
 * 
 * USE CASE: Order Placement with Undo Support
 * - Encapsulates order placement request
 * - Supports undo operation
 * - Maintains command state for rollback
 * 
 * SOLID Principles:
 * - Single Responsibility: Handles order placement only
 * - Command Pattern: Encapsulates request as object
 * 
 * @author Enterprise Design Patterns Team
 */
@RequiredArgsConstructor
public class PlaceOrderCommand implements Command {
    
    private final Order order;
    private Order placedOrder;
    private final String commandId = UUID.randomUUID().toString();
    
    @Override
    public CommandResult execute() {
        // Simulate order placement
        placedOrder = Order.builder()
                .orderId(UUID.randomUUID().toString())
                .accountId(order.getAccountId())
                .symbol(order.getSymbol())
                .side(order.getSide())
                .quantity(order.getQuantity())
                .price(order.getPrice())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .build();
        
        return CommandResult.builder()
                .success(true)
                .message("Order placed successfully")
                .data(placedOrder)
                .build();
    }
    
    @Override
    public CommandResult undo() {
        if (placedOrder == null) {
            return CommandResult.builder()
                    .success(false)
                    .message("Cannot undo: order was not placed")
                    .build();
        }
        
        return CommandResult.builder()
                .success(true)
                .message("Order placement undone")
                .data(placedOrder.getOrderId())
                .build();
    }
    
    @Override
    public String getCommandType() {
        return "PlaceOrder";
    }
    
    @Override
    public String getCommandId() {
        return commandId;
    }
}
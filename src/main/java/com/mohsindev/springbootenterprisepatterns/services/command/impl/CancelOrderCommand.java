package com.mohsindev.springbootenterprisepatterns.services.command.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.command.Command;
import com.mohsindev.springbootenterprisepatterns.dto.command.CommandResult;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

/**
 * Command to cancel an order.
 * 
 * USE CASE: Order cancellation with undo support
 * - Cancel placed orders
 * - Restore cancelled orders if needed
 * - Maintain order state for audit
 * 
 * @author Enterprise Design Patterns Team
 */
@RequiredArgsConstructor
public class CancelOrderCommand implements Command {
    
    private final Order order;
    private OrderStatus previousStatus;
    private final String commandId = UUID.randomUUID().toString();
    
    @Override
    public CommandResult execute() {
        if (order.getStatus() == OrderStatus.CANCELLED) {
            return CommandResult.builder()
                    .success(false)
                    .message("Order is already cancelled")
                    .build();
        }
        
        previousStatus = order.getStatus();
        order.setStatus(OrderStatus.CANCELLED);
        
        return CommandResult.builder()
                .success(true)
                .message("Order cancelled successfully")
                .data(order)
                .build();
    }
    
    @Override
    public CommandResult undo() {
        if (previousStatus == null) {
            return CommandResult.builder()
                    .success(false)
                    .message("Cannot undo: order was not cancelled")
                    .build();
        }
        
        order.setStatus(previousStatus);
        
        return CommandResult.builder()
                .success(true)
                .message("Order cancellation undone")
                .data(order)
                .build();
    }
    
    @Override
    public String getCommandType() {
        return "CancelOrder";
    }
    
    @Override
    public String getCommandId() {
        return commandId;
    }
}
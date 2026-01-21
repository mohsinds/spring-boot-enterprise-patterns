package com.mohsindev.springbootenterprisepatterns.services.command;

import com.mohsindev.springbootenterprisepatterns.dto.command.CommandResult;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.command.impl.PlaceOrderCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for CommandInvoker.
 * Tests command execution, undo functionality, and history management.
 * 
 * @author Enterprise Design Patterns Team
 */
class CommandInvokerTest {
    
    private CommandInvoker commandInvoker;
    private Order testOrder;
    
    @BeforeEach
    void setUp() {
        commandInvoker = new CommandInvoker();
        testOrder = Order.builder()
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
    }
    
    @Test
    void testExecuteCommand() {
        Command command = new PlaceOrderCommand(testOrder);
        CommandResult result = commandInvoker.execute(command);
        
        assertTrue(result.getSuccess());
        assertEquals(1, commandInvoker.getHistorySize());
    }
    
    @Test
    void testUndoCommand() {
        Command command = new PlaceOrderCommand(testOrder);
        commandInvoker.execute(command);
        
        CommandResult undoResult = commandInvoker.undo();
        
        assertTrue(undoResult.getSuccess());
        assertEquals(0, commandInvoker.getHistorySize());
    }
    
    @Test
    void testUndoEmptyHistory() {
        CommandResult undoResult = commandInvoker.undo();
        
        assertFalse(undoResult.getSuccess());
        assertEquals("No commands to undo", undoResult.getMessage());
    }
    
    @Test
    void testCommandHistory() {
        Command command1 = new PlaceOrderCommand(testOrder);
        Command command2 = new PlaceOrderCommand(testOrder);
        
        commandInvoker.execute(command1);
        commandInvoker.execute(command2);
        
        assertEquals(2, commandInvoker.getHistorySize());
        
        commandInvoker.undo();
        assertEquals(1, commandInvoker.getHistorySize());
    }
    
    @Test
    void testClearHistory() {
        Command command = new PlaceOrderCommand(testOrder);
        commandInvoker.execute(command);
        commandInvoker.execute(command);
        
        commandInvoker.clearHistory();
        
        assertEquals(0, commandInvoker.getHistorySize());
    }
}
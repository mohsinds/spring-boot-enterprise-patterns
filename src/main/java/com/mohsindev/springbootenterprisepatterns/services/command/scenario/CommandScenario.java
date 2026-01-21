package com.mohsindev.springbootenterprisepatterns.services.command.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.command.Command;
import com.mohsindev.springbootenterprisepatterns.services.command.CommandInvoker;
import com.mohsindev.springbootenterprisepatterns.dto.command.CommandResult;
import com.mohsindev.springbootenterprisepatterns.services.command.impl.CancelOrderCommand;
import com.mohsindev.springbootenterprisepatterns.services.command.impl.PlaceOrderCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing Command pattern.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CommandScenario {
    
    private final CommandInvoker commandInvoker;
    
    /**
     * Demo: Show command pattern with execute and undo operations.
     */
    public PatternDemoResponse runDemo() {
        List<Map<String, Object>> results = new ArrayList<>();
        
        // Create and execute PlaceOrder command
        Order order = Order.builder()
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        Command placeCommand = new PlaceOrderCommand(order);
        CommandResult placeResult = commandInvoker.execute(placeCommand);
        
        results.add(Map.of(
                "action", "Place Order",
                "commandId", placeCommand.getCommandId(),
                "result", placeResult,
                "historySize", commandInvoker.getHistorySize()
        ));
        
        // Execute CancelOrder command
        Order placedOrder = (Order) placeResult.getData();
        Command cancelCommand = new CancelOrderCommand(placedOrder);
        CommandResult cancelResult = commandInvoker.execute(cancelCommand);
        
        results.add(Map.of(
                "action", "Cancel Order",
                "commandId", cancelCommand.getCommandId(),
                "result", cancelResult,
                "historySize", commandInvoker.getHistorySize()
        ));
        
        // Undo cancel operation
        CommandResult undoResult = commandInvoker.undo();
        
        results.add(Map.of(
                "action", "Undo Cancel",
                "result", undoResult,
                "historySize", commandInvoker.getHistorySize()
        ));
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("useCase", "Order Management with Undo/Redo");
        metadata.put("benefits", List.of(
                "Audit trail",
                "Transaction rollback",
                "Command queuing",
                "Macro operations"
        ));
        
        return PatternDemoResponse.builder()
                .pattern("Command")
                .description("Encapsulates requests as objects, enabling undo, queuing, and logging")
                .result(results)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify command pattern behavior.
     */
    public PatternTestResponse runTest() {
        List<TestCheck> checks = new ArrayList<>();
        
        // Test 1: Command execution
        Order testOrder = Order.builder()
                .accountId("TEST-001")
                .symbol("TEST")
                .side(OrderSide.BUY)
                .quantity(10.0)
                .price(100.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        Command testCommand = new PlaceOrderCommand(testOrder);
        CommandResult result = commandInvoker.execute(testCommand);
        
        checks.add(TestCheck.builder()
                .name("Command Execution")
                .pass(result.getSuccess())
                .details("Command executed: " + result.getMessage())
                .build());
        
        // Test 2: Undo functionality
        int historySizeBeforeUndo = commandInvoker.getHistorySize();
        CommandResult undoResult = commandInvoker.undo();
        
        checks.add(TestCheck.builder()
                .name("Undo Functionality")
                .pass(undoResult.getSuccess() && commandInvoker.getHistorySize() < historySizeBeforeUndo)
                .details("Undo successful: " + undoResult.getMessage())
                .build());
        
        // Test 3: Command ID uniqueness
        Command command1 = new PlaceOrderCommand(testOrder);
        Command command2 = new PlaceOrderCommand(testOrder);
        
        checks.add(TestCheck.builder()
                .name("Command ID Uniqueness")
                .pass(!command1.getCommandId().equals(command2.getCommandId()))
                .details("Command IDs are unique")
                .build());
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("Command")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}
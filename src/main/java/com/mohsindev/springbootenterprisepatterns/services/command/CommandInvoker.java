package com.mohsindev.springbootenterprisepatterns.services.command;

import com.mohsindev.springbootenterprisepatterns.dto.command.CommandResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * Command Invoker that executes commands and maintains history for undo operations.
 * 
 * USE CASE: Order Management System
 * - Place, cancel, and replace orders with undo/redo capability
 * - Audit trail of all operations
 * - Transaction rollback support
 * - Command queuing for batch processing
 * 
 * SOLID Principles:
 * - Single Responsibility: Manages command execution and history
 * - Open/Closed: Can add new command types without modification
 * - Dependency Inversion: Depends on Command abstraction
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
public class CommandInvoker {
    
    private final Deque<Command> history = new ArrayDeque<>();
    private final Map<String, Command> executedCommands = new HashMap<>();
    
    /**
     * Execute a command and add it to history.
     * 
     * @param command The command to execute
     * @return Result of command execution
     */
    public CommandResult execute(Command command) {
        log.info("Executing command: {} with ID: {}", command.getCommandType(), command.getCommandId());
        
        CommandResult result = command.execute();
        
        if (result.getSuccess()) {
            history.push(command);
            executedCommands.put(command.getCommandId(), command);
            log.info("Command {} executed successfully", command.getCommandId());
        } else {
            log.warn("Command {} execution failed: {}", command.getCommandId(), result.getMessage());
        }
        
        return result;
    }
    
    /**
     * Undo the last executed command.
     * 
     * @return Result of undo operation
     */
    public CommandResult undo() {
        if (history.isEmpty()) {
            log.warn("No commands to undo");
            return CommandResult.builder()
                    .success(false)
                    .message("No commands to undo")
                    .build();
        }
        
        Command command = history.pop();
        log.info("Undoing command: {} with ID: {}", command.getCommandType(), command.getCommandId());
        
        CommandResult result = command.undo();
        executedCommands.remove(command.getCommandId());
        
        return result;
    }
    
    /**
     * Get execution history size.
     * 
     * @return Number of commands in history
     */
    public int getHistorySize() {
        return history.size();
    }
    
    /**
     * Clear command history.
     */
    public void clearHistory() {
        history.clear();
        executedCommands.clear();
        log.info("Command history cleared");
    }
}
package com.mohsindev.springbootenterprisepatterns.services.command;

import com.mohsindev.springbootenterprisepatterns.dto.command.CommandResult;

/**
 * Command interface for encapsulating requests as objects.
 * Command pattern: allows parameterization, queuing, logging, and undo operations.
 */
public interface Command {
    /**
     * Execute the command.
     */
    CommandResult execute();
    
    /**
     * Undo the command (if supported).
     */
    CommandResult undo();
    
    /**
     * Get command type name.
     */
    String getCommandType();
    
    /**
     * Get command ID.
     */
    String getCommandId();
}
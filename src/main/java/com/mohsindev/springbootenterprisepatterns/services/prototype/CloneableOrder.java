package com.mohsindev.springbootenterprisepatterns.services.prototype;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;

/**
 * Cloneable order interface.
 * Prototype pattern: allows cloning objects for snapshots and backtests.
 */
public interface CloneableOrder {
    /**
     * Create a deep copy of the order.
     */
    Order clone();
    
    /**
     * Create a snapshot for auditing.
     */
    Order createSnapshot();
}
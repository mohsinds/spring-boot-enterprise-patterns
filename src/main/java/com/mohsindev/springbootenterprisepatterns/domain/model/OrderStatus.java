package com.mohsindev.springbootenterprisepatterns.domain.model;

/**
 * Order status in the lifecycle state machine.
 */
public enum OrderStatus {
    PENDING,
    VALIDATED,
    PLACED,
    PARTIALLY_FILLED,
    FILLED,
    CANCELLED,
    REJECTED
}
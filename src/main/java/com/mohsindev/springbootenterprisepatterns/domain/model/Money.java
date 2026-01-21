package com.mohsindev.springbootenterprisepatterns.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Immutable money value with currency.
 * Follows Value Object pattern from DDD.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Money {
    private Double amount;
    private String currency;
    
    public static Money zero(String currency) {
        return new Money(0.0, currency);
    }
    
    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException(
                String.format("Cannot add %s and %s", this.currency, other.currency)
            );
        }
        return new Money(this.amount + other.amount, this.currency);
    }
    
    public Money subtract(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException(
                String.format("Cannot subtract %s and %s", this.currency, other.currency)
            );
        }
        return new Money(this.amount - other.amount, this.currency);
    }
}
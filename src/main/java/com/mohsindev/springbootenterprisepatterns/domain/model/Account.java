package com.mohsindev.springbootenterprisepatterns.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Represents a trading account with balance information.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private String accountId;
    private String accountName;
    private Double balance;
    private String currency;
    private LocalDateTime createdAt;
}
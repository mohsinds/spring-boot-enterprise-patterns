package com.mohsindev.springbootenterprisepatterns.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for payment responses.
 * Follows Single Responsibility Principle (SRP) - only responsible for carrying payment result data.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    
    private Boolean success;
    private String message;
    private String transactionId;
    private Double amount;
    private String paymentMethod;
}
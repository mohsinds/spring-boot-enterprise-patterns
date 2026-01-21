package com.mohsindev.springbootenterprisepatterns.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for payment requests.
 * Follows Single Responsibility Principle (SRP) - only responsible for carrying payment data.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Payment request with method-specific details")
public class PaymentRequest {
    
    @NotBlank(message = "{validation.payment.method.required}")
    @Schema(description = "{schema.payment.method}", example = "CREDIT_CARD", requiredMode = Schema.RequiredMode.REQUIRED)
    private String paymentMethod;

    @NotNull(message = "{validation.amount.required}")
    @Positive(message = "{validation.amount.positive}")
    @Schema(description = "{schema.payment.amount}", example = "120.50", requiredMode = Schema.RequiredMode.REQUIRED)
    private Double amount;
    
    // Credit Card fields
    @Size(min = 16, max = 19, message = "{validation.card.number.size}")
    @Schema(description = "{schema.card.number}", example = "4111111111111111")
    private String cardNumber;
    
    @Schema(description = "{schema.card.holder}", example = "John Doe")
    private String cardHolderName;
    
    @Schema(description = "{schema.card.expiry}", example = "12/28")
    private String expiryDate;
    
    @Schema(description = "{schema.card.cvv}", example = "123")
    private String cvv;
    
    // PayPal fields
    @Email(message = "{validation.email.invalid}")
    @Schema(description = "{schema.paypal.email}", example = "user@example.com")
    private String email;
    
    // Bank Transfer fields
    @Schema(description = "{schema.bank.account}", example = "1234567890")
    private String accountNumber;
    
    @Schema(description = "{schema.bank.routing}", example = "987654321")
    private String routingNumber;
    
    @Schema(description = "{schema.bank.name}", example = "Example Bank")
    private String bankName;
}
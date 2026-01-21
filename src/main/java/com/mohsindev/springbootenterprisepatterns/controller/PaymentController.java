package com.mohsindev.springbootenterprisepatterns.controller;

import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MessageService;
import com.mohsindev.springbootenterprisepatterns.service.strategy.PaymentContext;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for payment processing endpoints using Strategy pattern.
 * Follows Single Responsibility Principle (SRP) - handles HTTP requests for payments.
 * Follows Dependency Inversion Principle (DIP) - depends on PaymentContext abstraction.
 * 
 * This controller demonstrates the Strategy pattern implementation.
 */
@RestController
@RequestMapping("/api/patterns/strategy")
@RequiredArgsConstructor
@Tag(name = "Strategy Pattern - Payment Processing", description = "Demonstrates Strategy pattern with multiple payment methods")
public class PaymentController {
    
    private final PaymentContext paymentContext;
    private final MessageService messageService;
    
    /**
     * Process a payment using the strategy pattern.
     * POST /api/patterns/strategy/process
     * 
     * @param request Payment request with method and details
     * @return Payment response with transaction result
     */
    @Operation(
            summary = "Process payment using Strategy pattern",
            description = "Processes payment using different strategies (Credit Card, PayPal, Bank Transfer) based on payment method"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Payment processed successfully",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid payment request",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class)))
    })
    @PostMapping("/process")
    public ResponseEntity<PaymentResponse> processPayment(
            @Valid @RequestBody
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Payment request with method-specific details",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = PaymentRequest.class),
                            examples = {
                                    @ExampleObject(
                                            name = "Credit Card Payment",
                                            summary = "Example: Credit Card Payment",
                                            description = "Process payment using credit card",
                                            value = """
                                                    {
                                                      "paymentMethod": "CREDIT_CARD",
                                                      "amount": 120.50,
                                                      "cardNumber": "4111111111111111",
                                                      "cardHolderName": "John Doe",
                                                      "expiryDate": "12/28",
                                                      "cvv": "123"
                                                    }
                                                    """
                                    ),
                                    @ExampleObject(
                                            name = "PayPal Payment",
                                            summary = "Example: PayPal Payment",
                                            description = "Process payment using PayPal",
                                            value = """
                                                    {
                                                      "paymentMethod": "PAYPAL",
                                                      "amount": 50.00,
                                                      "email": "user@example.com"
                                                    }
                                                    """
                                    ),
                                    @ExampleObject(
                                            name = "Bank Transfer Payment",
                                            summary = "Example: Bank Transfer Payment",
                                            description = "Process payment using bank transfer",
                                            value = """
                                                    {
                                                      "paymentMethod": "BANK_TRANSFER",
                                                      "amount": 1000.00,
                                                      "accountNumber": "1234567890",
                                                      "routingNumber": "987654321",
                                                      "bankName": "Example Bank"
                                                    }
                                                    """
                                    )
                            }
                    )
            )
            PaymentRequest request) {
        try {
            PaymentResponse response = paymentContext.executePayment(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            PaymentResponse errorResponse = PaymentResponse.builder()
                    .success(false)
                    .message(e.getMessage())
                    .amount(request.getAmount())
                    .paymentMethod(request.getPaymentMethod())
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            PaymentResponse errorResponse = PaymentResponse.builder()
                    .success(false)
                    .message(messageService.getMessage("payment.processing.failed", e.getMessage()))
                    .amount(request.getAmount())
                    .paymentMethod(request.getPaymentMethod())
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    /**
     * Get list of available payment methods.
     * GET /api/patterns/strategy/methods
     * 
     * @return List of supported payment methods
     */
    @Operation(
            summary = "Get available payment methods",
            description = "Returns a list of all supported payment methods (CREDIT_CARD, PAYPAL, BANK_TRANSFER)"
    )
    @GetMapping("/methods")
    public ResponseEntity<List<String>> getAvailablePaymentMethods() {
        List<String> methods = paymentContext.getAvailablePaymentMethods();
        return ResponseEntity.ok(methods);
    }
    
    /**
     * Health check endpoint.
     * GET /api/patterns/strategy/health
     * 
     * @return Health status
     */
    @Operation(
            summary = "Health check",
            description = "Returns the health status of the payment service"
    )
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok(messageService.getMessage("payment.service.running"));
    }
}
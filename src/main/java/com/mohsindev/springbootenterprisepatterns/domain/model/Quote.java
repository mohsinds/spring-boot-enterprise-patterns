package com.mohsindev.springbootenterprisepatterns.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Market quote for a symbol.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Quote {
    private String symbol;
    private Double bid;
    private Double ask;
    private Double last;
    private LocalDateTime timestamp;
}
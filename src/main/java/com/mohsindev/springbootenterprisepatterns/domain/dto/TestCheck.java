package com.mohsindev.springbootenterprisepatterns.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Individual test check result.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestCheck {
    private String name;
    private Boolean pass;
    private String details;
}
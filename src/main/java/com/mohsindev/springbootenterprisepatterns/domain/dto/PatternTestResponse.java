package com.mohsindev.springbootenterprisepatterns.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Response for pattern test endpoints.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatternTestResponse {
    private String pattern;
    private String status; // "PASS" or "FAIL"
    private List<TestCheck> checks;
}
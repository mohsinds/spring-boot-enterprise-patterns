package com.mohsindev.springbootenterprisepatterns.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Response for pattern demo endpoints.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatternDemoResponse {
    private String pattern;
    private String description;
    private Object result;
    private Map<String, Object> metadata;
}
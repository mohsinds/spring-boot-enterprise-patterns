package com.mohsindev.springbootenterprisepatterns.dto.abstractfactory;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Gateway configuration.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GatewayConfig {
    private String providerName;
    private Map<String, String> settings;
}
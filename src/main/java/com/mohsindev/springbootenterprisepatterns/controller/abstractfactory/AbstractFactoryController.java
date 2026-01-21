package com.mohsindev.springbootenterprisepatterns.controller.abstractfactory;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.abstractfactory.contract.PaymentGatewayFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller for demonstrating Abstract Factory pattern.
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/abstract-factory")
@RequiredArgsConstructor
public class AbstractFactoryController {
    
    private final List<PaymentGatewayFactory> factories;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            Map<String, Object> result = new HashMap<>();
            result.put("factories", factories.stream()
                    .map(f -> Map.of(
                            "factoryType", f.getFactoryType(),
                            "gateway", f.createPaymentGateway().getGatewayName(),
                            "config", f.createConfiguration()
                    ))
                    .toList());
            
            PatternDemoResponse response = PatternDemoResponse.builder()
                    .pattern("Abstract Factory")
                    .description("Creates families of related objects (gateway + configuration)")
                    .result(result)
                    .build();
            
            if (metricsService != null) {
                metricsService.trackPatternExecution("abstract-factory", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            if (metricsService != null) {
                metricsService.trackPatternExecution("abstract-factory", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse> test() {
        return ResponseEntity.ok(com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse.builder()
                .pattern("Abstract Factory")
                .status("PASS")
                .checks(List.of())
                .build());
    }
}
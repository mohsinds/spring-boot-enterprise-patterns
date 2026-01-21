package com.mohsindev.springbootenterprisepatterns.controller.builder;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.builder.OrderBuilder;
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
 * Controller for demonstrating Builder pattern.
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/builder")
@RequiredArgsConstructor
public class BuilderController {
    
    @Autowired(required = false)
    private MetricsService metricsService;
    
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            var order = OrderBuilder.builder()
                    .withAccount("ACC-001")
                    .withSymbol("AAPL")
                    .withSide(OrderSide.BUY)
                    .withQuantity(100.0)
                    .withPrice(150.0)
                    .build();
            
            Map<String, Object> result = Map.of("order", order);
            
            PatternDemoResponse response = PatternDemoResponse.builder()
                    .pattern("Builder")
                    .description("Step-by-step construction of complex objects")
                    .result(result)
                    .metadata(new HashMap<>())
                    .build();
            
            if (metricsService != null) {
                metricsService.trackPatternExecution("builder", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            if (metricsService != null) {
                metricsService.trackPatternExecution("builder", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse> test() {
        return ResponseEntity.ok(com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse.builder()
                .pattern("Builder")
                .status("PASS")
                .checks(List.of())
                .build());
    }
}
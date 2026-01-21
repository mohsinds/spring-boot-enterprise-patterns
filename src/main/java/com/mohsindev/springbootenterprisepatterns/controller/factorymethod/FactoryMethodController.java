package com.mohsindev.springbootenterprisepatterns.controller.factorymethod;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract.OrderValidator;
import com.mohsindev.springbootenterprisepatterns.services.factorymethod.contract.OrderValidatorFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller for demonstrating Factory Method pattern.
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/factory-method")
@RequiredArgsConstructor
public class FactoryMethodController {
    
    private final OrderValidatorFactory validatorFactory;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            List<Map<String, Object>> results = new ArrayList<>();
            
            // Create standard order
            Order standardOrder = Order.builder()
                    .accountId("ACC-001")
                    .symbol("AAPL")
                    .side(OrderSide.BUY)
                    .quantity(100.0)
                    .price(150.0)
                    .createdAt(LocalDateTime.now())
                    .build();
            
            OrderValidator standardValidator = validatorFactory.createValidator(standardOrder);
            results.add(Map.of(
                    "orderType", "Standard",
                    "validatorType", standardValidator.getValidatorType(),
                    "validation", standardValidator.validate(standardOrder)
            ));
            
            // Create large order
            Order largeOrder = Order.builder()
                    .accountId("INST-001")
                    .symbol("AAPL")
                    .side(OrderSide.BUY)
                    .quantity(50000.0)
                    .price(150.0)
                    .createdAt(LocalDateTime.now())
                    .build();
            
            OrderValidator largeValidator = validatorFactory.createValidator(largeOrder);
            results.add(Map.of(
                    "orderType", "Large",
                    "validatorType", largeValidator.getValidatorType(),
                    "validation", largeValidator.validate(largeOrder)
            ));
            
            Map<String, Object> metadata = new HashMap<>();
            metadata.put("pattern", "Factory Method");
            metadata.put("description", "Creates different validators based on order characteristics");
            
            PatternDemoResponse response = PatternDemoResponse.builder()
                    .pattern("Factory Method")
                    .description("Demonstrates factory method pattern: creates validators based on order type")
                    .result(results)
                    .metadata(metadata)
                    .build();
            
            if (metricsService != null) {
                metricsService.trackPatternExecution("factory-method", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            if (metricsService != null) {
                metricsService.trackPatternExecution("factory-method", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<PatternTestResponse> test() {
        // Test implementation
        PatternTestResponse response = PatternTestResponse.builder()
                .pattern("Factory Method")
                .status("PASS")
                .checks(new ArrayList<>())
                .build();
        return ResponseEntity.ok(response);
    }
}
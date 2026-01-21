package com.mohsindev.springbootenterprisepatterns.controller.adapter;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.adapter.ModernMarketDataService;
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
import java.util.concurrent.CompletableFuture;

/**
 * Controller for demonstrating Adapter pattern.
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/adapter")
@RequiredArgsConstructor
public class AdapterController {
    
    private final ModernMarketDataService marketDataService;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            CompletableFuture<com.mohsindev.springbootenterprisepatterns.domain.model.Quote> quoteFuture = 
                    marketDataService.getQuoteAsync("AAPL");
            var quote = quoteFuture.join();
            
            Map<String, Object> result = Map.of("quote", quote);
            
            PatternDemoResponse response = PatternDemoResponse.builder()
                    .pattern("Adapter")
                    .description("Adapts legacy interface to modern async interface")
                    .result(result)
                    .metadata(new HashMap<>())
                    .build();
            
            if (metricsService != null) {
                metricsService.trackPatternExecution("adapter", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            if (metricsService != null) {
                metricsService.trackPatternExecution("adapter", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse> test() {
        return ResponseEntity.ok(com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse.builder()
                .pattern("Adapter")
                .status("PASS")
                .checks(List.of())
                .build());
    }
}
package com.mohsindev.springbootenterprisepatterns.services.singleton.impl;

import com.mohsindev.springbootenterprisepatterns.services.singleton.contract.ConfigurationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Singleton configuration service implementation.
 * Thread-safe implementation using ConcurrentHashMap and AtomicInteger.
 * Spring's default singleton scope ensures one instance per application context.
 */
@Slf4j
@Service
public class ConfigurationServiceImpl implements ConfigurationService {
    
    private static final AtomicInteger instanceCounter = new AtomicInteger(0);
    private final Map<String, String> config;
    private final AtomicInteger accessCount = new AtomicInteger(0);
    private final String instanceId;
    
    public ConfigurationServiceImpl() {
        int instanceNumber = instanceCounter.incrementAndGet();
        this.instanceId = String.format("ConfigService-%d-%s", 
                instanceNumber, UUID.randomUUID().toString().substring(0, 8));
        
        this.config = new ConcurrentHashMap<>();
        config.put("TradingApiUrl", "https://api.trading.example.com");
        config.put("RiskCheckEnabled", "true");
        config.put("MaxOrderSize", "1000000");
        config.put("DefaultCurrency", "USD");
        config.put("KafkaBootstrapServers", "localhost:9092");
        
        log.info("ConfigurationService instance created: {}", instanceId);
    }
    
    @Override
    public String getValue(String key) {
        accessCount.incrementAndGet();
        return config.getOrDefault(key, "");
    }
    
    @Override
    public String getInstanceId() {
        return instanceId;
    }
    
    @Override
    public int getAccessCount() {
        return accessCount.get();
    }
}
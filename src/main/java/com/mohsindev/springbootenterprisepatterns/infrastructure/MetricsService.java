package com.mohsindev.springbootenterprisepatterns.infrastructure;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * Metrics service for tracking application metrics.
 * Follows Single Responsibility Principle (SRP) - handles metrics only.
 * Integrates with Micrometer for Prometheus/metrics collection.
 * Requires spring-boot-starter-actuator dependency.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnBean(MeterRegistry.class)
public class MetricsService {

    private final MeterRegistry meterRegistry;

    /**
     * Increment a counter metric.
     */
    public void incrementCounter(String name, String... tags) {
        Counter.builder(name)
                .tags(tags)
                .register(meterRegistry)
                .increment();
    }

    /**
     * Record execution time.
     */
    public void recordTimer(String name, long duration, TimeUnit unit, String... tags) {
        Timer.builder(name)
                .tags(tags)
                .register(meterRegistry)
                .record(duration, unit);
    }

    /**
     * Track pattern execution.
     */
    public void trackPatternExecution(String patternName, long durationMs, boolean success) {
        recordTimer("pattern.execution", durationMs, TimeUnit.MILLISECONDS,
                "pattern", patternName,
                "status", success ? "success" : "failure");
        incrementCounter("pattern.execution.count",
                "pattern", patternName,
                "status", success ? "success" : "failure");
    }
}
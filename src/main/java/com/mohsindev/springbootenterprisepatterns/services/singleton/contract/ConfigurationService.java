package com.mohsindev.springbootenterprisepatterns.services.singleton.contract;

/**
 * Configuration service interface.
 * Singleton pattern: ensures single instance manages global configuration.
 * 
 * IMPORTANT NOTES ON SINGLETON IN DISTRIBUTED SYSTEMS:
 * ====================================================
 * 1. Singleton in Spring (@Scope("singleton")) only ensures ONE instance PER APPLICATION INSTANCE.
 *    - In Kubernetes with multiple pods, each pod has its own singleton instance.
 *    - This does NOT solve distributed concurrency problems.
 * 
 * 2. For distributed systems, use:
 *    - Database constraints (UNIQUE constraints, optimistic concurrency)
 *    - Distributed locks (Redis, etc.) - but beware of deadlocks and performance
 *    - Transactional outbox pattern for event publishing
 *    - Idempotency keys for operations
 * 
 * 3. Singleton is useful for:
 *    - In-memory caches (per-instance)
 *    - Configuration that doesn't need cross-instance consistency
 *    - Expensive resource initialization (connection pools, etc.)
 */
public interface ConfigurationService {
    /**
     * Get a configuration value by key.
     */
    String getValue(String key);
    
    /**
     * Get the instance ID (for demo purposes to show singleton behavior).
     */
    String getInstanceId();
    
    /**
     * Get access count (for demo purposes).
     */
    int getAccessCount();
}
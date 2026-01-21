package com.mohsindev.springbootenterprisepatterns.services.adapter;

/**
 * Legacy market data provider interface (incompatible with modern system).
 * Adapter pattern: adapts legacy interface to modern interface.
 */
public interface LegacyMarketDataProvider {
    /**
     * Get quote in legacy format (returns array).
     */
    String[] getQuoteLegacy(String symbol);
}
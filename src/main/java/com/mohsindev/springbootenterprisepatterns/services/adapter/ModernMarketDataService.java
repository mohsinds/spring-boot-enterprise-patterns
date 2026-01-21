package com.mohsindev.springbootenterprisepatterns.services.adapter;

import com.mohsindev.springbootenterprisepatterns.domain.model.Quote;

import java.util.concurrent.CompletableFuture;

/**
 * Modern market data service interface.
 */
public interface ModernMarketDataService {
    /**
     * Get quote asynchronously.
     */
    CompletableFuture<Quote> getQuoteAsync(String symbol);
}
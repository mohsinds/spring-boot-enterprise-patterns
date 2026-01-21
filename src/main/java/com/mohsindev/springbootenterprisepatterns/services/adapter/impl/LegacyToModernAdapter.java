package com.mohsindev.springbootenterprisepatterns.services.adapter.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Quote;
import com.mohsindev.springbootenterprisepatterns.services.adapter.LegacyMarketDataProvider;
import com.mohsindev.springbootenterprisepatterns.services.adapter.ModernMarketDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

/**
 * Adapter that adapts legacy market data provider to modern async interface.
 * Adapter pattern: allows incompatible interfaces to work together.
 */
@Component
@RequiredArgsConstructor
public class LegacyToModernAdapter implements ModernMarketDataService {
    
    private final LegacyMarketDataProvider legacyProvider;
    
    @Override
    public CompletableFuture<Quote> getQuoteAsync(String symbol) {
        return CompletableFuture.supplyAsync(() -> {
            // Adapt legacy synchronous call to async
            String[] legacyData = legacyProvider.getQuoteLegacy(symbol);
            
            // Convert legacy format [symbol, bid, ask, timestamp] to Quote
            return Quote.builder()
                    .symbol(legacyData[0])
                    .bid(Double.parseDouble(legacyData[1]))
                    .ask(Double.parseDouble(legacyData[2]))
                    .last((Double.parseDouble(legacyData[1]) + Double.parseDouble(legacyData[2])) / 2)
                    .timestamp(LocalDateTime.now())
                    .build();
        });
    }
}
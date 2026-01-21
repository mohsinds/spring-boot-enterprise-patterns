package com.mohsindev.springbootenterprisepatterns.services.adapter.impl;

import com.mohsindev.springbootenterprisepatterns.services.adapter.LegacyMarketDataProvider;
import org.springframework.stereotype.Component;

/**
 * Legacy market data provider implementation.
 * Returns data in legacy format: [symbol, bid, ask, timestamp]
 */
@Component
public class LegacyMarketDataProviderImpl implements LegacyMarketDataProvider {
    
    @Override
    public String[] getQuoteLegacy(String symbol) {
        // Simulate legacy API call
        return new String[]{
                symbol,
                "150.00",
                "150.05",
                String.valueOf(System.currentTimeMillis())
        };
    }
}
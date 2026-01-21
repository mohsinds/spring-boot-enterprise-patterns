package com.mohsindev.springbootenterprisepatterns.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * Configuration for internationalization (i18n) support.
 * Follows Single Responsibility Principle (SRP) - handles i18n configuration only.
 * 
 * Best Practices:
 * - Reloadable message source for development
 * - UTF-8 encoding support
 * - AcceptHeaderLocaleResolver for automatic locale detection from HTTP headers
 * - LocaleChangeInterceptor for manual locale switching via query parameter
 * - Default locale fallback
 * 
 * @author Enterprise Design Patterns Team
 */
@Configuration
public class MessageSourceConfig {

    /**
     * Configure MessageSource for internationalization.
     * 
     * @return Configured MessageSource bean
     */
    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        
        // Base name of message files (messages.properties, messages_en.properties, etc.)
        messageSource.setBasename("classpath:messages");
        
        // Enable UTF-8 encoding for proper character support
        messageSource.setDefaultEncoding("UTF-8");
        
        // Cache messages for 3600 seconds (1 hour) in production
        // Set to -1 to always reload in development
        messageSource.setCacheSeconds(3600);
        
        // Use message code as default message if not found
        messageSource.setUseCodeAsDefaultMessage(false);
        
        // Fallback to system locale if message not found
        messageSource.setFallbackToSystemLocale(true);
        
        return messageSource;
    }

    /**
     * Configure LocaleResolver for automatic locale detection.
     * Uses Accept-Language header from HTTP requests.
     * 
     * @return Configured LocaleResolver bean
     */
    @Bean
    public LocaleResolver localeResolver() {
        AcceptHeaderLocaleResolver localeResolver = new AcceptHeaderLocaleResolver();
        
        // Supported locales
        @SuppressWarnings("null")
        List<Locale> supportedLocales = Arrays.asList(
                Locale.ENGLISH,      // en
                new Locale("es"),    // es (Spanish)
                Locale.getDefault()  // System default
        );
        localeResolver.setSupportedLocales(supportedLocales);
        
        // Default locale (fallback)
        localeResolver.setDefaultLocale(Locale.ENGLISH);
        
        return localeResolver;
    }

    /**
     * Configure LocaleChangeInterceptor for manual locale switching.
     * Allows changing locale via query parameter: ?lang=en or ?lang=es
     * 
     * @return Configured LocaleChangeInterceptor bean
     */
    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {
        LocaleChangeInterceptor interceptor = new LocaleChangeInterceptor();
        
        // Query parameter name for locale change (e.g., ?lang=en)
        interceptor.setParamName("lang");
        
        return interceptor;
    }
}

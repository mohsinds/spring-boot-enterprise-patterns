package com.mohsindev.springbootenterprisepatterns.infrastructure;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.util.Locale;

/**
 * Service for accessing internationalized messages.
 * Follows Single Responsibility Principle (SRP) - handles message retrieval only.
 * 
 * Best Practices:
 * - Centralized message access
 * - Automatic locale resolution from LocaleContextHolder
 * - Support for parameterized messages
 * - Fallback to default locale if message not found
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageSource messageSource;

    /**
     * Get a message by key using the current locale.
     * 
     * @param key Message key
     * @return Localized message
     */
    public String getMessage(String key) {
        return getMessage(key, null);
    }

    /**
     * Get a message by key with arguments using the current locale.
     * 
     * @param key Message key
     * @param args Arguments for parameterized messages
     * @return Localized message
     */
    @SuppressWarnings("null")
    public String getMessage(String key, Object... args) {
        Locale locale = LocaleContextHolder.getLocale();
        return getMessage(key, args != null && args.length > 0 ? args : new Object[0], locale);
    }

    /**
     * Get a message by key with arguments for a specific locale.
     * 
     * @param key Message key
     * @param args Arguments for parameterized messages
     * @param locale Target locale
     * @return Localized message
     */
    @SuppressWarnings("null")
    public String getMessage(String key, Object[] args, Locale locale) {
        try {
            return messageSource.getMessage(key, args, locale);
        } catch (Exception e) {
            log.warn("Message key '{}' not found for locale '{}', returning key as fallback", key, locale);
            return key; // Fallback to key if message not found
        }
    }

    /**
     * Get a message by key with a default value if not found.
     * 
     * @param key Message key
     * @param defaultValue Default value if key not found
     * @return Localized message or default value
     */
    public String getMessageOrDefault(String key, String defaultValue) {
        return getMessageOrDefault(key, null, defaultValue);
    }

    /**
     * Get a message by key with arguments and a default value if not found.
     * 
     * @param key Message key
     * @param args Arguments for parameterized messages
     * @param defaultValue Default value if key not found
     * @return Localized message or default value
     */
    @SuppressWarnings("null")
    public String getMessageOrDefault(String key, Object[] args, String defaultValue) {
        Locale locale = LocaleContextHolder.getLocale();
        try {
            Object[] safeArgs = args != null ? args : new Object[0];
            return messageSource.getMessage(key, safeArgs, defaultValue, locale);
        } catch (Exception e) {
            log.warn("Message key '{}' not found for locale '{}', returning default value", key, locale);
            return defaultValue;
        }
    }
}

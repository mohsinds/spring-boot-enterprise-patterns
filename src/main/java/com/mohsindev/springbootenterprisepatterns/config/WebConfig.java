package com.mohsindev.springbootenterprisepatterns.config;

import com.mohsindev.springbootenterprisepatterns.interceptor.RequestLoggingInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

/**
 * Web configuration for interceptors and other web-related settings.
 * Follows Open/Closed Principle (OCP) - open for extension via WebMvcConfigurer.
 */
@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final RequestLoggingInterceptor requestLoggingInterceptor;
    private final LocaleChangeInterceptor localeChangeInterceptor;

    @Override
    @SuppressWarnings("null")
    public void addInterceptors(@NonNull InterceptorRegistry registry) {
        // Locale change interceptor (must be added first)
        registry.addInterceptor(localeChangeInterceptor);
        
        // Request logging interceptor
        registry.addInterceptor((HandlerInterceptor) requestLoggingInterceptor)
                .addPathPatterns("/api/**");
    }

    /**
     * Global CORS configuration.
     *
     * Note: For production, lock this down to your real frontend origins.
     */
    @Override
    public void addCorsMappings(@NonNull CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(
                        "http://localhost:3000",
                        "http://localhost:5173",
                        "http://localhost:8080"
                )
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(false)
                .maxAge(3600);
    }
}
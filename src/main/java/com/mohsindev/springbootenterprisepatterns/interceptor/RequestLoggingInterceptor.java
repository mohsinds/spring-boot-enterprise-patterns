package com.mohsindev.springbootenterprisepatterns.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;

/**
 * Request logging interceptor for tracking HTTP requests.
 * Logs request details, execution time, and correlation IDs.
 * Follows Single Responsibility Principle (SRP) - handles request logging only.
 */
@Slf4j
@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {

    private static final String CORRELATION_ID_HEADER = "X-Correlation-ID";
    private static final String START_TIME_ATTRIBUTE = "startTime";
    private static final String CORRELATION_ID_ATTRIBUTE = "correlationId";

    @Override
    public boolean preHandle(@NonNull HttpServletRequest request,
                             @NonNull HttpServletResponse response,
                             @NonNull Object handler) {
        long startTime = System.currentTimeMillis();
        String correlationId = getOrCreateCorrelationId(request);
        
        request.setAttribute(START_TIME_ATTRIBUTE, startTime);
        request.setAttribute(CORRELATION_ID_ATTRIBUTE, correlationId);
        response.setHeader(CORRELATION_ID_HEADER, correlationId);
        
        log.info("Incoming request: {} {} | Correlation-ID: {} | Remote: {}",
                request.getMethod(),
                request.getRequestURI(),
                correlationId,
                request.getRemoteAddr());
        
        return true;
    }

    @Override
    public void afterCompletion(@NonNull HttpServletRequest request,
                                @NonNull HttpServletResponse response,
                                @NonNull Object handler,
                                @Nullable Exception ex) {
        Long startTime = (Long) request.getAttribute(START_TIME_ATTRIBUTE);
        String correlationId = (String) request.getAttribute(CORRELATION_ID_ATTRIBUTE);
        
        if (startTime != null) {
            long duration = System.currentTimeMillis() - startTime;
            
            if (ex != null) {
                log.error("Request failed: {} {} | Status: {} | Duration: {}ms | Correlation-ID: {} | Error: {}",
                        request.getMethod(),
                        request.getRequestURI(),
                        response.getStatus(),
                        duration,
                        correlationId,
                        ex.getMessage());
            } else {
                log.info("Request completed: {} {} | Status: {} | Duration: {}ms | Correlation-ID: {}",
                        request.getMethod(),
                        request.getRequestURI(),
                        response.getStatus(),
                        duration,
                        correlationId);
            }
        }
    }

    private String getOrCreateCorrelationId(HttpServletRequest request) {
        String correlationId = request.getHeader(CORRELATION_ID_HEADER);
        if (correlationId == null || correlationId.isEmpty()) {
            correlationId = UUID.randomUUID().toString();
        }
        return correlationId;
    }
}
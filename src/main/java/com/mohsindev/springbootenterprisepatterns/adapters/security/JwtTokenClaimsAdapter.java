package com.mohsindev.springbootenterprisepatterns.adapters.security;

import com.mohsindev.springbootenterprisepatterns.domain.ports.TokenClaimsPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter implementation for TokenClaimsPort using Spring Security JWT.
 * This extracts claims from the JWT token in the security context.
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class JwtTokenClaimsAdapter implements TokenClaimsPort {
    
    private Optional<Jwt> getJwt() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof Jwt) {
            return Optional.of((Jwt) authentication.getPrincipal());
        }
        return Optional.empty();
    }
    
    @Override
    public Optional<Long> getTenantId() {
        return getJwt()
                .map(jwt -> jwt.getClaimAsString("tenant_id"))
                .map(tenantIdStr -> {
                    try {
                        return Long.parseLong(tenantIdStr);
                    } catch (NumberFormatException e) {
                        log.warn("Invalid tenant_id claim format: {}", tenantIdStr);
                        return null;
                    }
                });
    }
    
    @Override
    public Optional<Long> getUserId() {
        return getJwt()
                .map(jwt -> jwt.getSubject())
                .map(subject -> {
                    try {
                        return Long.parseLong(subject);
                    } catch (NumberFormatException e) {
                        log.warn("Invalid subject (user_id) claim format: {}", subject);
                        return null;
                    }
                });
    }
    
    @Override
    public List<String> getScopes() {
        return getJwt()
                .map(jwt -> {
                    Object scopeClaim = jwt.getClaim("scope");
                    if (scopeClaim instanceof String) {
                        return List.of(((String) scopeClaim).split(" "));
                    } else if (scopeClaim instanceof List) {
                        return ((List<?>) scopeClaim).stream()
                                .map(Object::toString)
                                .collect(Collectors.toList());
                    }
                    return Collections.<String>emptyList();
                })
                .orElse(Collections.emptyList());
    }
    
    @Override
    public List<String> getRoles() {
        return getJwt()
                .map(jwt -> {
                    Object rolesClaim = jwt.getClaim("roles");
                    if (rolesClaim instanceof List) {
                        return ((List<?>) rolesClaim).stream()
                                .map(Object::toString)
                                .collect(Collectors.toList());
                    }
                    // Fallback to authorities from authentication
                    return SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
                            .map(auth -> auth.getAuthority().replace("ROLE_", ""))
                            .collect(Collectors.toList());
                })
                .orElse(Collections.emptyList());
    }
    
    @Override
    public boolean hasScope(String scope) {
        return getScopes().contains(scope);
    }
    
    @Override
    public boolean hasRole(String role) {
        String roleToCheck = role.startsWith("ROLE_") ? role : "ROLE_" + role;
        return getRoles().stream()
                .anyMatch(r -> r.equals(role) || r.equals(roleToCheck));
    }
}

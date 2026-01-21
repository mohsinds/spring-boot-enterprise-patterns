package com.mohsindev.springbootenterprisepatterns.config;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;

import java.util.stream.Collectors;

/**
 * Customizes JWT tokens to include tenant_id and roles claims.
 */
public class JwtTokenCustomizer implements OAuth2TokenCustomizer<JwtEncodingContext> {
    
    @Override
    public void customize(JwtEncodingContext context) {
        // Only customize access tokens
        if (context.getTokenType() != null && "access_token".equals(context.getTokenType().getValue())) {
            // Add tenant_id claim (example: extract from user details or authentication)
            // For demo purposes, we'll use a default tenant_id
            // In production, this should come from the authenticated user's context
            context.getClaims().claim("tenant_id", "1");
            
            // Add roles claim
            var authorities = context.getPrincipal().getAuthorities();
            var roles = authorities.stream()
                    .map(GrantedAuthority::getAuthority)
                    .filter(authority -> authority.startsWith("ROLE_"))
                    .map(authority -> authority.replace("ROLE_", ""))
                    .collect(Collectors.toList());
            context.getClaims().claim("roles", roles);
        }
    }
}

package com.mohsindev.springbootenterprisepatterns.domain.ports;

import java.util.List;
import java.util.Optional;

/**
 * Port interface for extracting claims from JWT tokens.
 * Follows Hexagonal Architecture - abstracts token claim extraction.
 */
public interface TokenClaimsPort {
    
    /**
     * Extract tenant ID from JWT token.
     * @return Optional tenant ID
     */
    Optional<Long> getTenantId();
    
    /**
     * Extract user ID (subject) from JWT token.
     * @return Optional user ID
     */
    Optional<Long> getUserId();
    
    /**
     * Extract scopes from JWT token.
     * @return List of scopes
     */
    List<String> getScopes();
    
    /**
     * Extract roles from JWT token.
     * @return List of roles
     */
    List<String> getRoles();
    
    /**
     * Check if token has a specific scope.
     * @param scope Scope to check
     * @return true if scope is present
     */
    boolean hasScope(String scope);
    
    /**
     * Check if token has a specific role.
     * @param role Role to check
     * @return true if role is present
     */
    boolean hasRole(String role);
}

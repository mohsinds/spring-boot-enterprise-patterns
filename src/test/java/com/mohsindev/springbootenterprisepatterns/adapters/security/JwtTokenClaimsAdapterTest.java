package com.mohsindev.springbootenterprisepatterns.adapters.security;

import com.mohsindev.springbootenterprisepatterns.domain.ports.TokenClaimsPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JwtTokenClaimsAdapterTest {
    
    @Mock
    private SecurityContext securityContext;
    
    @Mock
    private Authentication authentication;
    
    @InjectMocks
    private JwtTokenClaimsAdapter tokenClaimsAdapter;
    
    private Jwt jwt;
    
    @BeforeEach
    void setUp() {
        SecurityContextHolder.setContext(securityContext);
    }
    
    @Test
    void testGetTenantId_Success() {
        // Given
        jwt = Jwt.withTokenValue("token")
                .header("alg", "RS256")
                .claim("tenant_id", "1")
                .subject("1")
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(3600))
                .build();
        
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(jwt);
        
        // When
        Optional<Long> result = tokenClaimsAdapter.getTenantId();
        
        // Then
        assertTrue(result.isPresent());
        assertEquals(1L, result.get());
    }
    
    @Test
    void testGetTenantId_NotFound() {
        // Given
        when(securityContext.getAuthentication()).thenReturn(null);
        
        // When
        Optional<Long> result = tokenClaimsAdapter.getTenantId();
        
        // Then
        assertFalse(result.isPresent());
    }
    
    @Test
    void testGetUserId_Success() {
        // Given
        jwt = Jwt.withTokenValue("token")
                .header("alg", "RS256")
                .claim("tenant_id", "1")
                .subject("123")
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(3600))
                .build();
        
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(jwt);
        
        // When
        Optional<Long> result = tokenClaimsAdapter.getUserId();
        
        // Then
        assertTrue(result.isPresent());
        assertEquals(123L, result.get());
    }
    
    @Test
    void testGetScopes_Success() {
        // Given
        jwt = Jwt.withTokenValue("token")
                .header("alg", "RS256")
                .claim("scope", "orders:read orders:write")
                .subject("1")
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(3600))
                .build();
        
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(jwt);
        
        // When
        List<String> result = tokenClaimsAdapter.getScopes();
        
        // Then
        assertNotNull(result);
        assertTrue(result.contains("orders:read"));
        assertTrue(result.contains("orders:write"));
    }
    
    @Test
    void testHasScope_Success() {
        // Given
        jwt = Jwt.withTokenValue("token")
                .header("alg", "RS256")
                .claim("scope", "orders:read orders:write")
                .subject("1")
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(3600))
                .build();
        
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(jwt);
        
        // When
        boolean result = tokenClaimsAdapter.hasScope("orders:read");
        
        // Then
        assertTrue(result);
    }
}

package com.mohsindev.springbootenterprisepatterns.controller;

import com.mohsindev.springbootenterprisepatterns.application.AuditService;
import com.mohsindev.springbootenterprisepatterns.domain.model.AuthEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Auth event operations.
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {
    
    private final AuditService auditService;
    
    @GetMapping("/events")
    @PreAuthorize("hasAuthority('SCOPE_orders:read')")
    public ResponseEntity<List<AuthEvent>> getAuthEvents(@RequestParam Long userId) {
        List<AuthEvent> events = auditService.getAuthEvents(userId);
        return ResponseEntity.ok(events);
    }
}

package com.mohsindev.springbootenterprisepatterns.controller;

import com.mohsindev.springbootenterprisepatterns.application.AuditService;
import com.mohsindev.springbootenterprisepatterns.domain.model.AuditEvent;
import com.mohsindev.springbootenterprisepatterns.dto.audit.AuditEventResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST controller for Audit operations.
 */
@RestController
@RequestMapping("/api/v1/audit")
@RequiredArgsConstructor
@Slf4j
public class AuditController {
    
    private final AuditService auditService;
    
    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_orders:read')")
    public ResponseEntity<List<AuditEventResponse>> getAuditEvents(
            @RequestParam String entityType,
            @RequestParam String entityId) {
        List<AuditEvent> events = auditService.getAuditEvents(entityType, entityId);
        List<AuditEventResponse> responses = events.stream()
                .map(AuditEventResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
}

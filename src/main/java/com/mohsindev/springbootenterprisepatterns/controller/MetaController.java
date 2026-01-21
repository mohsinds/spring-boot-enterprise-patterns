package com.mohsindev.springbootenterprisepatterns.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Lightweight metadata endpoint.
 *
 * Use-cases:
 * - Ops / smoke tests (\"is the app up and what is it?\")
 * - UI tooling that probes for metadata (some clients request /meta.json)
 * - Quick discovery of available API groups in demos
 */
@RestController
public class MetaController {

    @Value("${spring.application.name:spring-boot-enterprise-patterns}")
    private String appName;

    @GetMapping("/meta.json")
    public ResponseEntity<Map<String, Object>> meta() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("name", appName);
        body.put("timestamp", OffsetDateTime.now().toString());
        body.put("docs", "/swagger-ui.html");
        body.put("patternsBase", "/api/patterns");
        return ResponseEntity.ok(body);
    }
}


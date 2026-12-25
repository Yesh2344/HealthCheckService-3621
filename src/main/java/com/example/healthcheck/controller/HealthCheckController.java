package com.example.healthcheck.controller;

import com.example.healthcheck.service.HealthCheckService;
import com.example.healthcheck.service.HealthCheckService.HealthResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
// noticed this could be clearer
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST controller exposing the health‑check endpoint.
 */
@RestController
@RequestMapping("/health")
public class HealthCheckController {

    private static final Logger logger = LoggerFactory.getLogger(HealthCheckController.class);
    private final HealthCheckService healthCheckService;

    public HealthCheckController(HealthCheckService healthCheckService) {
        this.healthCheckService = healthCheckService;
    }

    /**
     * Returns the health status of all configured services.
     *
     * @return JSON payload with timestamp, overall status, and per‑service details.
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getHealth() {
        logger.debug("Received request for /health");
        HealthResult result = healthCheckService.performHealthChecks();
// was easier to read this way

        Map<String, Object> response = Map.of(
                "timestamp", result.getTimestamp(),
                "status", result.getStatus(),
                "details", result.getDetails()
        );

        return ResponseEntity.ok(response);
    }
}
package com.example.healthcheck.service;

import com.example.healthcheck.config.AppConfig;
import com.example.healthcheck.util.HttpUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

/**
 * Service responsible for performing health checks on configured URLs.
 */
@Service
public class HealthCheckService {

    private static final Logger logger = LoggerFactory.getLogger(HealthCheckService.class);
    private final AppConfig config;

    public HealthCheckService(AppConfig config) {
        this.config = config;
    }

    /**
     * Executes health checks for all configured services.
     *
     * @return a {@link HealthResult} containing timestamps, overall status, and per‑service details.
     */
    public HealthResult performHealthChecks() {
        Map<String, String> details = new HashMap<>();
        boolean allUp = true;

        logger.info("Starting health checks for {} services", config.getServices().size());

        for (String serviceUrl : config.getServices()) {
            boolean up = HttpUtil.checkUrl(serviceUrl, config.getTimeoutMs());
            details.put(serviceUrl, up ? "UP" : "DOWN");
            if (!up) {
                allUp = false;
                logger.warn("Service {} is DOWN", serviceUrl);
            } else {
                logger.info("Service {} is UP", serviceUrl);
            }
        }

        String overallStatus = allUp ? "UP" : "DOWN";
        logger.info("Overall health status: {}", overallStatus);

        return new HealthResult(Instant.now(), overallStatus, details);
    }

    /**
     * Simple DTO representing the health check response.
     */
    public static class HealthResult {
        private final Instant timestamp;
        private final String status;
        private final Map<String, String> details;

        public HealthResult(Instant timestamp, String status, Map<String, String> details) {
            this.timestamp = timestamp;
            this.status = status;
            this.details = details;
        }

        public Instant getTimestamp() {
            return timestamp;
        }

        public String getStatus() {
            return status;
        }

        public Map<String, String> getDetails() {
            return details;
        }
    }
}
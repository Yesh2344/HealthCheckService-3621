package com.example.healthcheck.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuration properties bound to the {@code healthcheck} prefix.
 */
@Configuration
@ConfigurationProperties(prefix = "healthcheck")
public class AppConfig {

    /**
     * List of service URLs to be health‑checked.
     */
    private List<String> services;

    /**
     * Connection timeout in milliseconds.
     */
    private int timeoutMs = 2000;

    // Getters and setters

    public List<String> getServices() {
        return services;
    }

    public void setServices(List<String> services) {
        this.services = services;
    }

    public int getTimeoutMs() {
        return timeoutMs;
    }

    public void setTimeoutMs(int timeoutMs) {
        this.timeoutMs = timeoutMs;
    }
}
package com.example.healthcheck.service;

import com.example.healthcheck.config.AppConfig;
import com.example.healthcheck.util.HttpUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class HealthCheckServiceTest {

    private AppConfig config;
    private HealthCheckService service;

    @BeforeEach
    void setUp() {
        config = new AppConfig();
        config.setServices(List.of(
                "https://service-up.example.com",
                "https://service-down.example.com"
        ));
        config.setTimeoutMs(1000);
        service = new HealthCheckService(config);
    }

    @Test
    void performHealthChecks_allScenarios() {
        // Mock static HttpUtil.checkUrl behavior
        try (MockedStatic<HttpUtil> mocked = Mockito.mockStatic(HttpUtil.class)) {
            mocked.when(() -> HttpUtil.checkUrl("https://service-up.example.com", 1000))
                    .thenReturn(true);
            mocked.when(() -> HttpUtil.checkUrl("https://service-down.example.com", 1000))
                    .thenReturn(false);

            HealthCheckService.HealthResult result = service.performHealthChecks();

            assertNotNull(result);
            assertEquals("DOWN", result.getStatus()); // because one service is down
            assertEquals(Instant.class, result.getTimestamp().getClass());

            Map<String, String> details = result.getDetails();
            assertEquals(2, details.size());
            assertEquals("UP", details.get("https://service-up.example.com"));
            assertEquals("DOWN", details.get("https://service-down.example.com"));
        }
    }

    @Test
    void performHealthChecks_allUp() {
        try (MockedStatic<HttpUtil> mocked = Mockito.mockStatic(HttpUtil.class)) {
            mocked.when(() -> HttpUtil.checkUrl(Mockito.anyString(), Mockito.anyInt()))
                    .thenReturn(true);

            HealthCheckService.HealthResult result = service.performHealthChecks();

            assertEquals("UP", result.getStatus());
            result.getDetails().values().forEach(status -> assertEquals("UP", status));
        }
    }
}
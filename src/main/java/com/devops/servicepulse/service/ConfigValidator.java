package com.devops.servicepulse.service;

import java.util.Set;

/**
 * Validates deployment runtime configuration parameters against safe operational bounds.
 */
public class ConfigValidator {

    private static final Set<String> ALLOWED_ENVIRONMENTS = Set.of("dev", "staging", "production");

    public void validateServiceConfig(String environment, int port, int replicas, int timeoutMs) {
        if (environment == null || !ALLOWED_ENVIRONMENTS.contains(environment.trim().toLowerCase())) {
            throw new IllegalArgumentException(
                "Invalid environment '" + environment + "'. Allowed values: dev, staging, production"
            );
        }
        if (port < 1 || port > 65535) {
            throw new IllegalArgumentException("Port must be between 1 and 65535, got: " + port);
        }
        if (replicas < 1 || replicas > 50) {
            throw new IllegalArgumentException("Replicas must be between 1 and 50, got: " + replicas);
        }
        if (timeoutMs < 100 || timeoutMs > 60000) {
            throw new IllegalArgumentException("Timeout must be between 100 and 60000 ms, got: " + timeoutMs);
        }
    }
}

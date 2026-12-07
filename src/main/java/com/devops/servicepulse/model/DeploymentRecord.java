package com.devops.servicepulse.model;

import java.util.Objects;

/**
 * Represents a single CI/CD deployment execution record.
 */
public record DeploymentRecord(
    String serviceName,
    String environment,
    long durationMs,
    boolean succeeded
) {
    public DeploymentRecord {
        if (serviceName == null || serviceName.isBlank()) {
            throw new IllegalArgumentException("serviceName must not be blank");
        }
        if (environment == null || environment.isBlank()) {
            throw new IllegalArgumentException("environment must not be blank");
        }
        if (durationMs < 0) {
            throw new IllegalArgumentException("durationMs must be non-negative");
        }
        serviceName = serviceName.trim();
        environment = environment.trim().toLowerCase();
        Objects.requireNonNull(serviceName);
    }
}

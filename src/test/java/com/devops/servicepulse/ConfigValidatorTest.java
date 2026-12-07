package com.devops.servicepulse;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.devops.servicepulse.service.ConfigValidator;
import org.junit.jupiter.api.Test;

class ConfigValidatorTest {

    private final ConfigValidator validator = new ConfigValidator();

    @Test
    void acceptsValidDeploymentConfigurations() {
        assertDoesNotThrow(() -> validator.validateServiceConfig("dev", 3000, 1, 1000));
        assertDoesNotThrow(() -> validator.validateServiceConfig("staging", 8080, 2, 5000));
        assertDoesNotThrow(() -> validator.validateServiceConfig("PRODUCTION", 443, 10, 15000));
    }

    @Test
    void rejectsOutOfBoundsOrUnsupportedParameters() {
        assertThrows(IllegalArgumentException.class, () -> validator.validateServiceConfig("qa-unknown", 8080, 2, 1000));
        assertThrows(IllegalArgumentException.class, () -> validator.validateServiceConfig("production", 0, 2, 1000));
        assertThrows(IllegalArgumentException.class, () -> validator.validateServiceConfig("production", 8080, 0, 1000));
        assertThrows(IllegalArgumentException.class, () -> validator.validateServiceConfig("production", 8080, 2, 50));
    }
}

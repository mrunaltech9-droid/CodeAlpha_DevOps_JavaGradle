package com.devops.servicepulse.model;

/**
 * Aggregated deployment pipeline health and SLA metrics.
 */
public record PipelineMetrics(
    int totalRuns,
    int successfulRuns,
    int failedRuns,
    double successRatePercent,
    double averageDurationMs,
    long maxDurationMs,
    String healthGrade
) {
    public String formatSummary() {
        return String.format(
            "Runs: %d (Passed: %d, Failed: %d) | Success Rate: %.2f%% | Avg Duration: %.1f ms | Max: %d ms | Grade: %s",
            totalRuns,
            successfulRuns,
            failedRuns,
            successRatePercent,
            averageDurationMs,
            maxDurationMs,
            healthGrade
        );
    }
}

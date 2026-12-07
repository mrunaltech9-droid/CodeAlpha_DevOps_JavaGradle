package com.devops.servicepulse.service;

import com.devops.servicepulse.model.DeploymentRecord;
import com.devops.servicepulse.model.PipelineMetrics;
import java.util.List;

/**
 * Computes SLA, success rate, and duration metrics from deployment records.
 */
public class MetricsAnalyzer {

    public PipelineMetrics analyze(List<DeploymentRecord> records) {
        if (records == null || records.isEmpty()) {
            throw new IllegalArgumentException("At least one DeploymentRecord is required for analysis");
        }

        int total = records.size();
        int passed = 0;
        long sumDuration = 0;
        long maxDuration = 0;

        for (DeploymentRecord record : records) {
            if (record == null) {
                throw new IllegalArgumentException("DeploymentRecord entries must not be null");
            }
            if (record.succeeded()) {
                passed++;
            }
            sumDuration += record.durationMs();
            if (record.durationMs() > maxDuration) {
                maxDuration = record.durationMs();
            }
        }

        int failed = total - passed;
        double successRate = (passed * 100.0) / total;
        double avgDuration = (double) sumDuration / total;
        String grade = classifyHealth(successRate);

        return new PipelineMetrics(total, passed, failed, successRate, avgDuration, maxDuration, grade);
    }

    public String classifyHealth(double successRatePercent) {
        if (successRatePercent >= 95.0) {
            return "HEALTHY";
        }
        if (successRatePercent >= 80.0) {
            return "DEGRADED";
        }
        return "CRITICAL";
    }
}

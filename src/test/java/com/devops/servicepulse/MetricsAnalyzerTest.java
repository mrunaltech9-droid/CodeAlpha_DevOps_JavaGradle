package com.devops.servicepulse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.devops.servicepulse.model.DeploymentRecord;
import com.devops.servicepulse.model.PipelineMetrics;
import com.devops.servicepulse.service.MetricsAnalyzer;
import java.util.List;
import org.junit.jupiter.api.Test;

class MetricsAnalyzerTest {

    private final MetricsAnalyzer analyzer = new MetricsAnalyzer();

    @Test
    void computesHealthyGradeWhenSuccessRateIsAtLeast95Percent() {
        List<DeploymentRecord> records = List.of(
            new DeploymentRecord("api", "production", 1000, true),
            new DeploymentRecord("web", "production", 2000, true)
        );
        PipelineMetrics metrics = analyzer.analyze(records);
        assertEquals(2, metrics.totalRuns());
        assertEquals(2, metrics.successfulRuns());
        assertEquals(0, metrics.failedRuns());
        assertEquals(100.0, metrics.successRatePercent(), 0.01);
        assertEquals(1500.0, metrics.averageDurationMs(), 0.01);
        assertEquals(2000L, metrics.maxDurationMs());
        assertEquals("HEALTHY", metrics.healthGrade());
    }

    @Test
    void computesDegradedAndCriticalGradesCorrectly() {
        List<DeploymentRecord> degradedRuns = List.of(
            new DeploymentRecord("s1", "staging", 500, true),
            new DeploymentRecord("s2", "staging", 500, true),
            new DeploymentRecord("s3", "staging", 500, true),
            new DeploymentRecord("s4", "staging", 500, true),
            new DeploymentRecord("s5", "staging", 500, false)
        );
        assertEquals("DEGRADED", analyzer.analyze(degradedRuns).healthGrade());

        List<DeploymentRecord> criticalRuns = List.of(
            new DeploymentRecord("s1", "staging", 500, true),
            new DeploymentRecord("s2", "staging", 500, false)
        );
        assertEquals("CRITICAL", analyzer.analyze(criticalRuns).healthGrade());
    }

    @Test
    void rejectsEmptyRecordList() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.analyze(List.of()));
    }
}

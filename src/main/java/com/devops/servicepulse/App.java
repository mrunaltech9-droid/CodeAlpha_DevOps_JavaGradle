package com.devops.servicepulse;

import com.devops.servicepulse.model.DeploymentRecord;
import com.devops.servicepulse.model.PipelineMetrics;
import com.devops.servicepulse.service.ConfigValidator;
import com.devops.servicepulse.service.MetricsAnalyzer;
import java.io.PrintStream;
import java.util.List;

/**
 * CLI entrypoint for ServicePulse Metrics & Configuration Engine.
 */
public class App {

    public static final String APP_VERSION = "1.0.0";

    private final MetricsAnalyzer analyzer;
    private final ConfigValidator validator;

    public App() {
        this(new MetricsAnalyzer(), new ConfigValidator());
    }

    public App(MetricsAnalyzer analyzer, ConfigValidator validator) {
        this.analyzer = analyzer;
        this.validator = validator;
    }

    public static void main(String[] args) {
        int code = new App().execute(args, System.out, System.err);
        if (code != 0) {
            System.exit(code);
        }
    }

    public int execute(String[] args, PrintStream out, PrintStream err) {
        String command = (args == null || args.length == 0) ? "--demo" : args[0].trim();

        switch (command) {
            case "--version" -> {
                out.println("ServicePulse Gradle CLI v" + APP_VERSION);
                return 0;
            }
            case "--help" -> {
                printUsage(out);
                return 0;
            }
            case "--validate-config" -> {
                return handleValidateConfig(args, out, err);
            }
            case "--demo" -> {
                return runDemo(out);
            }
            default -> {
                err.println("Unknown option: " + command);
                printUsage(err);
                return 1;
            }
        }
    }

    private int handleValidateConfig(String[] args, PrintStream out, PrintStream err) {
        if (args.length < 5) {
            err.println("Usage: --validate-config <env> <port> <replicas> <timeoutMs>");
            return 1;
        }
        try {
            String env = args[1];
            int port = Integer.parseInt(args[2]);
            int replicas = Integer.parseInt(args[3]);
            int timeoutMs = Integer.parseInt(args[4]);
            validator.validateServiceConfig(env, port, replicas, timeoutMs);
            out.printf("[PASS] Config valid: env=%s, port=%d, replicas=%d, timeoutMs=%d%n",
                env, port, replicas, timeoutMs);
            return 0;
        } catch (RuntimeException ex) {
            err.println("[FAIL] Configuration error: " + ex.getMessage());
            return 1;
        }
    }

    private int runDemo(PrintStream out) {
        List<DeploymentRecord> sampleRuns = List.of(
            new DeploymentRecord("api-gateway", "production", 1420, true),
            new DeploymentRecord("auth-service", "production", 1890, true),
            new DeploymentRecord("billing-worker", "staging", 2310, true),
            new DeploymentRecord("search-indexer", "staging", 3150, false),
            new DeploymentRecord("notification-svc", "production", 1120, true)
        );

        PipelineMetrics metrics = analyzer.analyze(sampleRuns);
        validator.validateServiceConfig("production", 8080, 3, 5000);

        out.println("============================================================");
        out.println("ServicePulse Metrics & Config Engine v" + APP_VERSION);
        out.println("============================================================");
        for (DeploymentRecord record : sampleRuns) {
            out.printf(" - %-18s [%-10s] %4d ms | %s%n",
                record.serviceName(),
                record.environment(),
                record.durationMs(),
                record.succeeded() ? "SUCCESS" : "FAILED");
        }
        out.println("------------------------------------------------------------");
        out.println(metrics.formatSummary());
        out.println("Config Gate: [PASS] production:8080 (replicas=3, timeout=5000ms)");
        return 0;
    }

    private void printUsage(PrintStream stream) {
        stream.println("Usage: servicepulse [--demo | --version | --help | --validate-config <env> <port> <replicas> <timeoutMs>]");
    }
}

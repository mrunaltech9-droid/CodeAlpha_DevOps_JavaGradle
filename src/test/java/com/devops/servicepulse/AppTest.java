package com.devops.servicepulse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void demoCommandOutputsSummaryAndExitsZero() {
        ByteArrayOutputStream outBuf = new ByteArrayOutputStream();
        ByteArrayOutputStream errBuf = new ByteArrayOutputStream();
        App app = new App();

        int code = app.execute(new String[] {"--demo"}, new PrintStream(outBuf), new PrintStream(errBuf));
        String stdout = outBuf.toString(StandardCharsets.UTF_8);

        assertEquals(0, code);
        assertTrue(stdout.contains("ServicePulse Metrics & Config Engine"));
        assertTrue(stdout.contains("Grade: DEGRADED"));
        assertTrue(stdout.contains("Config Gate: [PASS]"));
    }

    @Test
    void validateConfigCommandHandlesValidAndInvalidInputs() {
        App app = new App();

        ByteArrayOutputStream okOut = new ByteArrayOutputStream();
        ByteArrayOutputStream okErr = new ByteArrayOutputStream();
        int okCode = app.execute(
            new String[] {"--validate-config", "staging", "8080", "3", "2000"},
            new PrintStream(okOut),
            new PrintStream(okErr)
        );
        assertEquals(0, okCode);
        assertTrue(okOut.toString(StandardCharsets.UTF_8).contains("[PASS]"));

        ByteArrayOutputStream badOut = new ByteArrayOutputStream();
        ByteArrayOutputStream badErr = new ByteArrayOutputStream();
        int badCode = app.execute(
            new String[] {"--validate-config", "invalid-env", "8080", "3", "2000"},
            new PrintStream(badOut),
            new PrintStream(badErr)
        );
        assertEquals(1, badCode);
        assertTrue(badErr.toString(StandardCharsets.UTF_8).contains("[FAIL]"));
    }

    @Test
    void versionAndUnknownFlagsWorkAsExpected() {
        App app = new App();

        ByteArrayOutputStream verOut = new ByteArrayOutputStream();
        int verCode = app.execute(new String[] {"--version"}, new PrintStream(verOut), new PrintStream(new ByteArrayOutputStream()));
        assertEquals(0, verCode);
        assertTrue(verOut.toString(StandardCharsets.UTF_8).contains("1.0.0"));

        ByteArrayOutputStream unknownErr = new ByteArrayOutputStream();
        int unknownCode = app.execute(new String[] {"--bogus"}, new PrintStream(new ByteArrayOutputStream()), new PrintStream(unknownErr));
        assertEquals(1, unknownCode);
        assertTrue(unknownErr.toString(StandardCharsets.UTF_8).contains("Unknown option"));
    }
}

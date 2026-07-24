package com.sample;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.File;

import org.junit.jupiter.api.Test;

class LegacyInspectionWorkflowTest {

    @Test
    void buildsAnInspectionReportFromFileYamlJsonAndEndpoint() throws Exception {
        LegacyInspectionWorkflow workflow = new LegacyInspectionWorkflow();

        LegacyInspectionWorkflow.InspectionReport report = workflow.inspect(
            new File("sample.json").toURI().toURL(),
            "mode: audit",
            "{\"items\":[{\"id\":1},{\"id\":2}]}",
            "https://security.example.test/inspect"
        );

        assertFalse(report.symbolicLink());
        assertEquals("audit", report.mode());
        assertEquals(2, report.itemCount());
        assertEquals("https://security.example.test/inspect?mode=audit", report.requestUri().toString());
    }
}

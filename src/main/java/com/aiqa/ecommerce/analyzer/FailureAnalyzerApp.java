package com.aiqa.ecommerce.analyzer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.util.List;

public class FailureAnalyzerApp {

    public static void main(String[] args) {

        String reportPath = "target/surefire-reports/TEST-TestSuite.xml";
        String outputPath = "output/failure-analysis.json";

        try {
            // Step 1: Parse TestNG XML report
            FailureReportParser parser = new FailureReportParser();

            List<FailureReport> failures = parser.parseFailures(reportPath);

            System.out.println("Total failures found: " + failures.size());

            if (failures.isEmpty()) {
                System.out.println("No failures found. Analysis skipped.");
                return;
            }

            // Step 2: Analyze failures using Gemini AI

            JsonNode analysis;

            try (TestFailureAnalyzer analyzer = new TestFailureAnalyzer()) {
                  analysis = analyzer.analyzeFailures(failures);
            }

            // Step 3: Save AI analysis as JSON
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            File outputFile = new File(outputPath);

            File parentDirectory = outputFile.getParentFile();

            if (parentDirectory != null) {
                parentDirectory.mkdirs();
            }

            mapper.writeValue(outputFile, analysis);

            System.out.println("AI failure analysis completed.");
            System.out.println("Analysis saved to: " + outputFile.getAbsolutePath());

        } catch (Exception e) {
            System.err.println("Failure Analyzer execution failed:");
            e.printStackTrace();
        }
    }
}
package com.aiqa.ecommerce.analyzer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.HttpOptions;

import java.util.List;

public class TestFailureAnalyzer implements AutoCloseable  {

    private static final String MODEL = "gemini-3.5-flash";

    private Client client;
    private final ObjectMapper objectMapper;

    public TestFailureAnalyzer() {

        String apiKey = System.getenv("GEMINI_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "GEMINI_API_KEY is not configured.");
        }

        HttpOptions httpOptions = HttpOptions.builder()
                .timeout(120000)
                .build();

        this.client = Client.builder()
                .apiKey(apiKey)
                .httpOptions(httpOptions)
                .build();

        this.objectMapper = new ObjectMapper();
    }

    public JsonNode analyzeFailures(List<FailureReport> failures)
            throws Exception {

        if (failures == null || failures.isEmpty()) {
            throw new IllegalArgumentException(
                    "No test failures available for analysis.");
        }

        String failureData = objectMapper.writeValueAsString(failures);

        String prompt = """
                You are a Senior QA Automation Engineer.

                Analyze the following Selenium TestNG failures.

                For each failure, identify:
                1. Test name.
                2. Exception type.
                3. Failure summary.
                4. Evidence from the stack trace.
                5. Likely root cause.
                6. Recommended solution.
                7. Prevention steps.

                Distinguish confirmed evidence from assumptions.
                Do not invent missing information.

                Return ONLY valid JSON in this structure:

                {
                  "totalFailures": 0,
                  "analysis": [
                    {
                      "testName": "",
                      "exceptionType": "",
                      "failureSummary": "",
                      "evidence": "",
                      "rootCause": "",
                      "recommendedSolution": "",
                      "preventionSteps": []
                    }
                  ]
                }

                FAILURE DATA:
                %s
                """.formatted(failureData);

        GenerateContentConfig config = GenerateContentConfig.builder()
                .responseMimeType("application/json")
                .build();

        System.out.println("Analyzing test failures with Gemini...");

        GenerateContentResponse response = client.models.generateContent(
                MODEL,
                prompt,
                config);

        String json = response.text();

        if (json == null || json.isBlank()) {
            throw new Exception("Gemini returned an empty response.");
        }

        return objectMapper.readTree(json);
    }

    @Override
    public void close() {
    client.close();
    }
}
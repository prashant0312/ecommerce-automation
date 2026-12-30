
package com.aiqa.ecommerce.ai;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.HttpOptions;

import java.io.IOException;
import java.util.List;

public class GeminiTestCaseGenerator {

    private static final String MODEL = "gemini-3.5-flash";

    private final Client client;
    private final ObjectMapper objectMapper;

    public GeminiTestCaseGenerator() {

        String apiKey = System.getenv("GEMINI_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "GEMINI_API_KEY is not configured in this terminal.");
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

    public List<TestCase> generateTestCases(String userStory)
            throws IOException {

        if (userStory == null || userStory.isBlank()) {
            throw new IllegalArgumentException(
                    "User story must not be empty.");
        }

        String prompt = """
                You are a Senior QA Engineer.

                Analyze the following user story and generate exactly
                5 comprehensive software test cases.

                COVERAGE:
                1. Positive scenarios.
                2. Negative scenarios.
                3. Boundary scenarios where applicable.
                4. Realistic edge cases.

                REQUIREMENTS:
                1. Assign unique IDs: TC-001 to TC-005.
                2. Assign priorities: P1, P2, or P3.
                3. Include meaningful preconditions.
                4. Provide numbered execution steps.
                5. Define one clear expected result per test case.
                6. Avoid duplicate scenarios.
                7. Do not invent application-specific behavior.
                8. Identify sample test data clearly.
                9. Never assume unspecified validation rules,
                   security policies, redirects, or error messages.
                10. If expected behavior is unspecified, state:
                    "Requirement clarification needed."
                11. Separate confirmed requirements from assumptions.

                OUTPUT:
                Return ONLY a valid JSON array.
                Do not include Markdown or explanations.

                Each object must contain:
                id, title, priority, preconditions, steps, expectedResult.

                The steps field must be an array of strings.

                USER STORY:
                %s
                """.formatted(userStory);

        GenerateContentConfig config = GenerateContentConfig.builder()
                .responseMimeType("application/json")
                .build();

        System.out.println("Generating 5 test cases with Gemini...");

        GenerateContentResponse response = client.models.generateContent(
                MODEL,
                prompt,
                config);

        String json = response.text();

        if (json == null || json.isBlank()) {
            throw new IOException("Gemini returned an empty response.");
        }

        List<TestCase> testCases = objectMapper.readValue(
                json,
                new TypeReference<List<TestCase>>() {
                });

        if (testCases.size() != 5) {
            throw new IOException(
                    "Expected 5 test cases, but Gemini returned "
                            + testCases.size());
        }

        for (int i = 0; i < testCases.size(); i++) {
            testCases.get(i).setId(
                    String.format("TC-%03d", i + 1));
        }

        return testCases;
    }
}

package com.aiqa.ecommerce.ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TestCaseGeneratorApp {

    public static void main(String[] args) throws IOException {

        String userStory;

        if (args.length > 0) {
            userStory = String.join(" ", args);
        } else {
            userStory = """
                    As a registered user,
                    I want to log in with my username and password,
                    so that I can access my account.
                    """;
        }

        System.out.println("Generating test cases with Gemini...");

        GeminiTestCaseGenerator generator =
                new GeminiTestCaseGenerator();

        List<TestCase> testCases =
                generator.generateTestCases(userStory);

        Path outputDirectory = Path.of("output");
        Files.createDirectories(outputDirectory);

        Path outputFile =
                outputDirectory.resolve("generated-test-cases.json");

        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        mapper.writeValue(outputFile.toFile(), testCases);

        System.out.println("Generated test cases: " + testCases.size());
        System.out.println("Saved to: " + outputFile.toAbsolutePath());
    }
}

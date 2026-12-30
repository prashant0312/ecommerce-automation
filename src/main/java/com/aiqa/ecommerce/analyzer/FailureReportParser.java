package com.aiqa.ecommerce.analyzer;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class FailureReportParser {

    public List<FailureReport> parseFailures(String reportPath) {

        List<FailureReport> failures = new ArrayList<>();

        try {
            File reportFile = new File(reportPath);

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setXIncludeAware(false);
            factory.setExpandEntityReferences(false);

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(reportFile);

            NodeList testCases = document.getElementsByTagName("testcase");

            for (int i = 0; i < testCases.getLength(); i++) {

                Element testCase = (Element) testCases.item(i);

                NodeList failureNodes = testCase.getElementsByTagName("failure");

                if (failureNodes.getLength() > 0) {

                    Element failureElement = (Element) failureNodes.item(0);

                    String testName = testCase.getAttribute("name");
                    String className = testCase.getAttribute("classname");
                    String exceptionType = failureElement.getAttribute("type");
                    String failureMessage = failureElement.getAttribute("message");
                    String stackTrace = failureElement.getTextContent();

                    FailureReport failure = new FailureReport(
                            testName,
                            className,
                            exceptionType,
                            failureMessage,
                            stackTrace
                    );

                    failures.add(failure);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse TestNG XML report: " + reportPath, e);
        }

        return failures;
    }
}
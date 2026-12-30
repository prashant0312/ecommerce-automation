# AI-Powered QA Automation Portfolio

A Java-based QA Automation portfolio demonstrating Selenium WebDriver automation, AI-powered test case generation, and AI-driven test failure analysis.

Built using **Java 21, Selenium WebDriver, TestNG, Maven, Google Gemini AI, and GitHub Actions**.

This repository contains three practical automation projects designed to demonstrate real-world QA Automation Engineer / SDET skills.

## Projects Overview

| Project | Description | Status |
|---|---|---|
| Project 1: E-Commerce Automation Framework | Selenium Java UI automation using POM, TestNG, and ExtentReports | Completed |
| Project 2: AI Test Case Generator | Generates structured test cases from user stories using Gemini AI | Completed |
| Project 3: AI Test Failure Analyzer | Analyzes TestNG failures and generates AI-powered debugging recommendations | Completed |

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver 4.55.0 | Browser automation |
| TestNG | Test execution and assertions |
| Maven | Build and dependency management |
| Page Object Model | Maintainable automation architecture |
| ExtentReports | HTML test reporting |
| Jackson | JSON serialization and deserialization |
| Google Gemini AI | AI-powered test generation and failure analysis |
| Google GenAI SDK | Gemini API integration |
| Git and GitHub | Version control |
| GitHub Actions | CI/CD automation |

---

# Project 1: E-Commerce Automation Framework

## Overview

A Selenium Java automation framework for testing the [DemoBlaze](https://www.demoblaze.com/) e-commerce application.

The framework follows the Page Object Model (POM) design pattern and uses TestNG for test execution.

### Key Features

- Selenium WebDriver browser automation.
- Page Object Model architecture.
- TestNG test execution and assertions.
- Maven dependency and build management.
- ExtentReports HTML reporting.
- Automatic failure screenshot capture.
- Headless browser execution for CI.
- Selenium Manager for browser driver management.
- Environment-based test credentials.
- GitHub Actions CI/CD integration.

### Test Scenarios

| Test Class | Purpose |
|---|---|
| LoginTest.java | Valid and invalid login scenarios |
| CartTest.java | Shopping cart functionality |

### Framework Execution

```powershell
mvn clean test
```

### Reports

| Output | Location |
|---|---|
| ExtentReports | `target/ExtentReports/ExtentReport.html` |
| Surefire reports | `target/surefire-reports/` |
| Failure screenshots | `target/screenshots/` |

Screenshots are captured when a test fails.

### Verified Results

Latest successful local execution:

| Metric | Result |
|---|---:|
| Tests executed | 4 |
| Passed | 4 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |

---

# Project 2: AI Test Case Generator

## Overview

An AI-powered test case generation application that converts user stories into structured test cases using Google Gemini AI.

The application accepts a user story, sends it to the Gemini API, processes the response, and generates structured JSON test cases.

### Key Features

- User story-based test case generation.
- Google Gemini AI integration.
- Generates five test cases per request.
- Structured test case model using Java.
- JSON response processing using Jackson.
- Automatic output directory creation.
- Saves generated test cases as JSON.

### Generated Test Case Structure

Each generated test case contains:

| Field | Description |
|---|---|
| ID | Unique test case identifier |
| Title | Test scenario description |
| Priority | Test execution priority |
| Preconditions | Conditions required before execution |
| Steps | Detailed test execution steps |
| Expected Result | Expected application behavior |

### Execution

Configure the Gemini API key as an environment variable.

```powershell
$env:GEMINI_API_KEY = "your_gemini_api_key"
```

Run the application:

```powershell
mvn exec:java "-Dexec.mainClass=com.aiqa.ecommerce.ai.TestCaseGeneratorApp" "-Dexec.classpathScope=runtime"
```

### Generated Output

```text
output/
└── generated-test-cases.json
```

The generated JSON contains five AI-generated test cases.

---

# Project 3: AI Test Failure Analyzer

## Overview

An AI-powered failure analysis application that reads TestNG execution reports, identifies failed tests, and uses Google Gemini AI to generate debugging insights and recommended solutions.

The application extracts failure information from Maven Surefire XML reports and sends the relevant information to Gemini for analysis.

### Key Features

- Reads TestNG XML execution reports.
- Parses failed test cases using Java DOM.
- Extracts exception types and failure messages.
- Identifies potential root causes.
- Generates AI-powered debugging recommendations.
- Provides preventive actions.
- Produces structured JSON analysis reports.
- Uses secure XML parsing configurations.

### Failure Analysis Workflow

1. Execute Selenium automation tests.
2. Generate TestNG/Surefire XML reports.
3. Parse failed test cases.
4. Extract exception details and stack traces.
5. Send failure information to Gemini AI.
6. Generate root cause analysis and recommended solutions.
7. Save the analysis as JSON.

### Execution

First, execute the test suite:

```powershell
mvn clean test
```

Then run the analyzer in a separate Java process:

```powershell
mvn exec:exec "-Dexec.executable=java" "-Dexec.args=-classpath %classpath com.aiqa.ecommerce.analyzer.FailureAnalyzerApp"
```

### Input

```text
target/surefire-reports/TEST-TestSuite.xml
```

### Generated Output

```text
output/
└── failure-analysis.json
```

### Example Analysis

The analyzer was tested using a ChromeDriver and Chrome version mismatch.

It successfully identified:

- Exception: `SessionNotCreatedException`
- Failure location: `BaseTest.setUp()`
- Root cause: Browser and ChromeDriver version incompatibility.
- Recommended solution: Use Selenium Manager or compatible browser driver versions.
- Prevention: Implement browser and driver compatibility checks.

---

# Repository Structure

```text
ecommerce-automation/
│
├── .github/
│   └── workflows/
│       └── maven-tests.yml
│
├── src/
│   ├── main/
│   │   └── java/com/aiqa/ecommerce/
│   │       ├── ai/
│   │       │   ├── GeminiTestCaseGenerator.java
│   │       │   ├── TestCase.java
│   │       │   └── TestCaseGeneratorApp.java
│   │       │
│   │       └── analyzer/
│   │           ├── FailureAnalyzerApp.java
│   │           ├── FailureReport.java
│   │           ├── FailureReportParser.java
│   │           └── TestFailureAnalyzer.java
│   │
│   └── test/
│       └── java/com/aiqa/ecommerce/
│           ├── base/
│           │   └── BaseTest.java
│           ├── pages/
│           │   ├── CartPage.java
│           │   ├── HomePage.java
│           │   └── LoginPage.java
│           ├── reports/
│           │   ├── ExtentReportManager.java
│           │   └── ExtentTestListener.java
│           ├── tests/
│           │   ├── CartTest.java
│           │   └── LoginTest.java
│           └── utils/
│               └── ScreenshotUtil.java
│
├── output/
│   ├── generated-test-cases.json
│   └── failure-analysis.json
│
├── .gitignore
├── pom.xml
├── testng.xml
└── README.md
```

---

## Prerequisites

Install the following:

- JDK 21
- Apache Maven 3.9+
- Git
- Google Chrome
- Google Gemini API key
- Visual Studio Code or another Java-compatible IDE

Verify your installations:

```powershell
java -version
mvn -version
git --version
```

## Setup and Execution

### 1. Clone the repository

```powershell
git clone https://github.com/prashant0312/ecommerce-automation.git
cd ecommerce-automation
```

### 2. Configure environment variables

For Selenium login tests:

```powershell
$env:DEMOBLAZE_USERNAME = "your_demoblaze_username"
$env:DEMOBLAZE_PASSWORD = "your_demoblaze_password"
```

For Gemini AI applications:

```powershell
$env:GEMINI_API_KEY = "your_gemini_api_key"
```

Use your own registered DemoBlaze test account and valid Gemini API key.

Never commit actual credentials or API keys to source control.

### 3. Run Project 1

```powershell
mvn clean test
```

### 4. Run Project 2

```powershell
mvn exec:java "-Dexec.mainClass=com.aiqa.ecommerce.ai.TestCaseGeneratorApp" "-Dexec.classpathScope=runtime"
```

### 5. Run Project 3

Execute the test suite first, then run:

```powershell
mvn exec:exec "-Dexec.executable=java" "-Dexec.args=-classpath %classpath com.aiqa.ecommerce.analyzer.FailureAnalyzerApp"
```

---

## GitHub Actions CI/CD

The project includes a GitHub Actions workflow:

`.github/workflows/maven-tests.yml`

The workflow supports:

- Push events to `main` and `master`.
- Pull requests targeting `main` and `master`.
- Manual execution through GitHub Actions.

### CI Pipeline

1. Checks out the repository.
2. Sets up Java 21.
3. Configures Maven caching.
4. Executes the Maven test suite.
5. Uploads test reports and screenshots as workflow artifacts.

Test credentials are managed through GitHub Actions repository secrets.

[View GitHub Actions Runs](https://github.com/prashant0312/ecommerce-automation/actions)

---

## Engineering Practices Demonstrated

- Selenium WebDriver automation.
- Page Object Model design pattern.
- TestNG test execution and assertions.
- Maven build and dependency management.
- Reusable Java automation components.
- JSON serialization and deserialization.
- REST-based Gemini AI integration.
- XML parsing and failure extraction.
- AI-assisted root cause analysis.
- Environment-based secret management.
- Git and GitHub version control.
- CI/CD pipeline integration.
- Automated reporting and debugging.

## Future Enhancements

- [ ] Expand end-to-end checkout and payment test coverage.
- [ ] Integrate REST Assured API automation.
- [ ] Add cross-browser execution.
- [ ] Convert AI-generated test cases into executable Selenium tests.
- [ ] Integrate AI failure analysis into the CI/CD pipeline.
- [ ] Add data-driven testing.
- [ ] Add architecture diagrams and project demonstration videos.

---

## Author

**Prashant Kale**

QA Automation Engineer | SDET | Java | Selenium | TestNG | API Testing | Playwright | AI-Assisted Testing

GitHub: [prashant0312](https://github.com/prashant0312)

**Repository:** [AI-Powered E-Commerce Automation](https://github.com/prashant0312/ecommerce-automation)

---

This repository demonstrates the integration of traditional test automation engineering with AI-assisted quality engineering workflows.
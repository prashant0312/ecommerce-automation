package com.aiqa.ecommerce.analyzer;

public class FailureReport {

    private String testName;
    private String className;
    private String exceptionType;
    private String failureMessage;
    private String stackTrace;

    public FailureReport() {
    }

    public FailureReport(String testName, String className,
                         String exceptionType, String failureMessage,
                         String stackTrace) {
        this.testName = testName;
        this.className = className;
        this.exceptionType = exceptionType;
        this.failureMessage = failureMessage;
        this.stackTrace = stackTrace;
    }

    public String getTestName() {
        return testName;
    }

    public String getClassName() {
        return className;
    }

    public String getExceptionType() {
        return exceptionType;
    }

    public String getFailureMessage() {
        return failureMessage;
    }

    public String getStackTrace() {
        return stackTrace;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setExceptionType(String exceptionType) {
        this.exceptionType = exceptionType;
    }

    public void setFailureMessage(String failureMessage) {
        this.failureMessage = failureMessage;
    }

    public void setStackTrace(String stackTrace) {
        this.stackTrace = stackTrace;
    }
}
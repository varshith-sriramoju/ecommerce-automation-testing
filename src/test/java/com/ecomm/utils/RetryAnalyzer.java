package com.ecomm.utils;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

// Simple JUnit extension to retry once: implement TestExecutionExceptionHandler to re-run logic is non-trivial.
// For simplicity, tests can be re-run via CI retry or use the Maven Surefire rerunFailingTestsCount property.
// This file kept as placeholder for future JUnit 5 retry extension.
public class RetryAnalyzer implements TestExecutionExceptionHandler {
    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable throwable) throws Throwable {
        throw throwable; // no-op: placeholder
    }
}

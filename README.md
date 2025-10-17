# ecommerce-automation
Selenium E2E starter repo (Java + JUnit 5 + POM + Allure)

## What this repo shows
- Page Object Model (POM) design
- Data-driven test example (CSV/Excel)
- Screenshot capture on failure & Allure attachments
- Retry logic (JUnit extension example)
- Jenkins pipeline example

## Prerequisites
- Java 17+
- Maven
- Chrome or Firefox installed (or set up Grid)

## Run tests locally
- Run default suite: `mvn clean test`
- Run with specific browser: `mvn clean test -Dbrowser=firefox`
- Headless: `mvn clean test -Dheadless=true`

## View Allure report
- After test run: `mvn allure:serve` (if allure-maven plugin & CLI installed)
- Or configure Jenkins to publish Allure results

## How to present in interview
- Show `mvn clean test` run, then open `/target/screenshots` and Allure report
- Explain POM structure, why we use DriverFactory, and how data-driven tests work
- Highlight Jenkinsfile steps and how CI schedules run

## Resume bullets
- Built an E2E Selenium automation framework using Java, JUnit 5, POM and Allure; integrated CI via Jenkins and implemented data-driven tests and retry logic to reduce flaky failures.

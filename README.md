# Playwright E2E - Java (Demo Webshop)

## Overview
Automated E2E test suite using Playwright Java, Page Object Model, Junit, and data-driven tests.

## Prerequisites
- Java 17+ installed
- Maven 3.6+
- Internet access to download dependencies & Playwright browsers

## Setup (one-time)
1. Clone repository
2. From project root run:
   mvn -Dplaywright.install=true test -DskipTests=false

This will:
- install Java dependencies,
- install Playwright browsers,
- run the test suite.

## Run tests only
To run tests:
  mvn test

## Test artifacts
- Screenshots on failure: `test-output/screenshots/`
- Videos: `test-output/videos/`
- Traces: `test-output/traces/`

## Test data
- `src/test/resources/testdata.json` contains two datasets (modify emails to ensure uniqueness).

## Notes / Assumptions
- Selectors were created based on demowebshop.tricentis.com common structure — adjust selectors if the site structure differs.
- Payment flow is simulated using demo card numbers (site may not call a real gateway).
- Tests are headless by default. To run headed, change `new BrowserType.LaunchOptions().setHeadless(false)` in `setUp()`.

## Single-command execution
  mvn -Dplaywright.install=true test

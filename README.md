# 🛒 Ecommerce App Testing – Playwright E2E JUnit Suite

## 📌 Project Overview

This repository contains **end-to-end automated test scripts** for the Ecommerce Web Application using **Playwright with Java and JUnit**. The tests cover critical user flows like **login, registration, product search, add-to-cart, and checkout**, alongside supporting **manual test scenarios** for areas not automated.

---

## ⚙️ Environment & Tools

| Tool / Component     | Version / Details           |
| -------------------- | --------------------------- |
| **Java**             | 17                          |
| **Maven**            | 3.8+                        |
| **Playwright Java**  | 1.41+                       |
| **JUnit 5**          | 5.9+                        |
| **OS**               | Windows 10 / Windows 11     |
| **Browser Support**  | Chromium, Firefox, WebKit   |
| **IDE**              | IntelliJ IDEA / VS Code     |
| **Terminal / Shell** | PowerShell / Command Prompt |

---

## 🛠 Setup Instructions

Follow these steps to clone, build, and run the test suite:

1. **Clone the repository**

```bash
git clone https://github.com/YourUsername/playwright-e2e-junit.git
cd playwright-e2e-junit
```

2. **Install dependencies & browsers**

```bash
mvn install
mvn playwright:install
```

3. **Run the test suite**

* **Run all tests**

```bash
mvn clean test
```

* **Run a specific test class**

```bash
mvn test -Dtest=E2EPurchaseTest
```

4. **Optional: Run with debug logs**

```bash
mvn test -X
```

---

## 🧪 Test Scenarios

### 1️⃣ Automated Test Coverage (Playwright E2E)

| Test ID | Scenario Description | Steps Covered                                 |
| ------- | -------------------- | --------------------------------------------- |
| TC\_001 | User Login           | Login with valid credentials, check dashboard |
| TC\_002 | User Registration    | Fill registration form, verify success        |
| TC\_003 | Product Search       | Search by name/category, validate results     |
| TC\_004 | Add to Cart          | Add product to cart, verify cart count        |
| TC\_005 | Purchase Flow        | Checkout process including payment simulation |
| TC\_006 | Logout               | Click logout and validate redirection         |

### 2️⃣ Manual Test Coverage

| Area              | Scenario Description                               |
| ----------------- | -------------------------------------------------- |
| UI Responsiveness | Test layout on desktop, tablet, mobile             |
| Accessibility     | Screen reader checks, keyboard navigation          |
| Edge Cases        | Blank inputs, invalid formats, invalid promo codes |
| Security Checks   | Session timeout, password visibility               |

---

## 📂 Artifacts & Reports

All test artifacts are saved during test execution for debugging and reporting purposes.

| Artifact Type | Location / Notes                                 |
| ------------- | ------------------------------------------------ |
| Test Reports  | `target/surefire-reports/`                       |
| Screenshots   | `target/screenshots/` (auto-captured on failure) |
| Videos        | `target/videos/` (full test session recording)   |
| Logs / Traces | `target/playwright-traces/`                      |

> **Tip:** Enable traces in Playwright by updating your test setup:

```java
browser.newContext(new Browser.NewContextOptions().setRecordVideoDir(Paths.get("target/videos")));
```

---

## 🔗 Notes

* Ensure **Java 17** and **Maven 3.8+** are installed.
* Recommended **headless mode** for CI/CD pipelines:

```java
browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
```

* Keep the **browser and Playwright versions consistent** with your CI environment.
* Review `pom.xml` for dependency updates.

---

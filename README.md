#  EYOUTH Automation Testing Project

Automated testing framework for [eyouthlearning.com](https://eyouthlearning.com) using **Selenium WebDriver**, **Java**, and **TestNG**.

## 🛠 Tech Stack
* [cite_start]**Language:** Java 17 [cite: 7]
* [cite_start]**Automation Tool:** Selenium WebDriver 4.31.0 [cite: 8]
* [cite_start]**Test Framework:** TestNG 7.11.0 [cite: 9]
* [cite_start]**Build Tool:** Maven [cite: 10]
* [cite_start]**Design Pattern:** Page Object Model (POM) [cite: 11]
* [cite_start]**Reporting:** Allure Report 2.30.0 [cite: 12]

##  Project Structure
* [cite_start]`src/main/java/base`: Setup and teardown configurations. [cite: 15]
* [cite_start]`src/main/java/pages`: POM classes for website pages. [cite: 16]
* [cite_start]`src/test/java/tests`: Test scripts covering 11 test cases. [cite: 5, 18]

##  Test Case Coverage & Findings
[cite_start]The framework covers 11 test cases including registration, login, course search, and footer validation. [cite: 5]

| TC# | Description | Status | Note |
|-----|-------------|--------|------|
| TC3 | Open Registration Page | ✅ Pass | [cite_start]URL contains `/signup` [cite: 22] |
| TC8 | Facebook Link | ✅ Pass | [cite_start]Opens in a new tab [cite: 22] |
| TC10| YouTube Link | ❌ Fail (Bug) | [cite_start]**Bug Found:** YouTube icon is missing in the actual footer. [cite: 57] |
| TC1 | Search Validation | ❌ Fail (Bug) | [cite_start]**Bug Found:** Page title/URL doesn't update dynamically. [cite: 43] |
| TC4 | Empty Username Registration | ❌ Fail | [cite_start]Validation handled via React state (Toast) instead of DOM error. [cite: 57] |

> [cite_start]**Note:** Failed tests (Red) in the report represent real discrepancies between the provided requirements and the live website behavior. [cite: 86]

##  How to Run
1. git clone https://github.com/malakwaelkamall-cloud/automation-testing-project.git
2. [cite_start]Update `src/test/resources/config.properties` with your credentials. [cite: 55]
3. Run tests:
   ```bash
   mvn clean test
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

## 📊 Test Case Coverage

| TC# | Test Case Description | Status | Note / Bug Found |
|:---:|-----------------------|:------:|------------------|
| TC1 | Search Validation | ❌ Fail | **Bug:** Page title/URL doesn't update dynamically. |
| TC2 | Login with Valid Credentials | ✅ Pass | |
| TC3 | Navigation to Signup Page | ✅ Pass | Verified URL contains `/signup` |
| TC4 | Empty Username Registration | ❌ Fail | Validation handled via Toast instead of DOM error. |
| TC5 | Registration with Valid Data | ✅ Pass | |
| TC6 | Login with Invalid Credentials | ✅ Pass | |
| TC7 | Forget Password Link | ✅ Pass | |
| TC8 | Facebook Social Link | ✅ Pass | Verified opens in a new tab. |
| TC9 | Instagram Social Link | ✅ Pass | |
| TC10| YouTube Social Link | ❌ Fail | **Bug Found:** YouTube icon is missing in the actual footer. |
| TC11| Terms and Conditions Link | ✅ Pass | |

> **Note:** Failed tests (Red) in the report represent real discrepancies between the provided requirements and the live website behavior.uTube icon is missing in footer.
TC11,Terms and Conditions Link,✅ Pass,

> [cite_start]**Note:** Failed tests (Red) in the report represent real discrepancies between the provided requirements and the live website behavior. [cite: 86]

##  How to Run
1. git clone https://github.com/malakwaelkamall-cloud/automation-testing-project.git
2. [cite_start]Update `src/test/resources/config.properties` with your credentials. [cite: 55]
3. Run tests:
   ```bash
   mvn clean test
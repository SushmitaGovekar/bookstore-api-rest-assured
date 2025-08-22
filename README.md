# Bookstore API Framework
## Overview
This Project contains Automated API tests for the Bookstore Application.
This framework is implemented using **Java, Rest assured**, and **TestNG** with **gradle** build management tool, and **Allure** for reporting

- Java - Programming language
- Rest assured - for API automation
- TestNG - for test execution
- Gradle - build management tool
- Allure Reporting - for test reporting

## Test approach / Flows

- Both positive and negative test cases are covered, including - Success, Authentication failures, Validation errors
- Each Test case is designed as an independent flow. For example

  - **LoginTest :**  verify login and signup flow
  - **BookStoreTest :** validate fetching all books, adding, deleting and updating a book and error handling cases
  - **HealthCheckTest :** Vaidate health of api

## Reliability & Maintainability

- Reusable Request Builder: Common request specs (headers, content type, logging).
- Environment-driven Config: Base URLs, credentials, and tokens are loaded from property files (qa.properties, prod.properties).
- Assertions: Status codes, response payload fields validated.
- Faster feedback in CI/CD pipelines.
- Allure Reports: Clear and visual insights into test execution.

## Challenges & Solutions
- Challenge: Different environments (QA, Prod). 
- Solution: Implemented a PropertyReader to load env-specific configs.


## Running Tests
The tests are integrated with GitHub Actions to automatically execute on every push, with reports generated.

to run test
```bash 
   ./gradlew BookStoreTest
   ```
- and to generate allure report
```bash
   allure serve allure-results
   ```

## Continuous Integration (CI)

- GitHub Actions pipeline configured (.github/workflows/bookstore-test.yml).
- On each push:
    - Set up Java & Gradle.
    - Run unit & integration tests.
    - Generate Allure results.
    - Upload reports as CI artifacts

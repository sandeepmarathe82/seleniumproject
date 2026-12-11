# Reusable Selenium Java Automation Framework (v2)

Java 17+, Selenium 4, Maven, TestNG, Page Object Model, ExtentReports, failure screenshots, Log4j2, Excel/JSON test-data helpers, environment profiles, retry support and REST Assured API tests.

## Requirements
- JDK 17+ and Maven 3.8+
- Chrome, Firefox or Edge installed for UI tests
- Internet on first run for Maven dependencies and Selenium Manager driver resolution

## Run
```bash
mvn clean test
mvn clean test -Denv=qa -Dbrowser=chrome
mvn clean test -Denv=staging -Dbrowser=firefox -Dheadless=true
mvn clean test -DbaseUrl=https://your-app.example.com -DapiBaseUrl=https://your-api.example.com
mvn clean test -DretryCount=1
```

## New project setup
1. Set URLs and browser defaults in `src/test/resources/config-<env>.properties` or Maven `-D` properties.
2. Replace demo locators in `pages/LoginPage.java`.
3. Replace demo credentials and assertions in `tests/ui/LoginTest.java`. Use environment variables/secrets manager for credentials.
4. Add app-specific page objects and tests; register test classes in `testng.xml`.
5. Put test data under `src/test/resources/testdata/`.

## Outputs
- Extent report: `reports/ExtentReport.html`
- Failure screenshots: `reports/screenshots/`
- Logs: `logs/automation.log`
- TestNG/Surefire: `target/surefire-reports/`

## Parallel execution
Driver instances and Extent test nodes use ThreadLocal. The provided suite is sequential by default. To enable parallel methods, change the suite to `parallel="methods"` and set a suitable `thread-count`. Ensure test accounts and data are isolated before parallelizing.

## Data helpers
`ExcelUtils.getCellData(path, sheet, row, column)` uses zero-based indexes. `JsonUtils.readJson(path, YourPojo.class)` reads JSON into a Java model.

## Notes
Selenium Manager resolves browser drivers automatically. API tests use REST Assured and do not need a browser. Retry is disabled by default; use it only for known transient failures, not to mask product defects. Never commit secrets or run destructive tests against production. This is a reusable starter: application-specific locators, workflows, API contracts, test accounts and assertions must still be supplied for each application.

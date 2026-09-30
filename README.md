# SauceDemo Selenium Automation Framework

A Java 17, Selenium 4, and TestNG UI automation framework for [SauceDemo](https://www.saucedemo.com/). The project demonstrates Page Object Model design, Excel-backed test data, explicit waits, failure screenshots, Extent Reports, and GitHub Actions CI.

## Prerequisites

- Java 17 or newer
- Maven 3.8 or newer
- Google Chrome
- Network access for Maven dependencies and WebDriverManager's driver setup

## Run the suite

From the repository root, run (the Maven Wrapper downloads the configured Maven release when required). Chrome runs headlessly by default:

```bash
./mvnw clean test
```

To open a visible browser window while debugging, set `HEADLESS=false`:

```bash
HEADLESS=false ./mvnw clean test
```

Override the application URL if needed:

```bash
./mvnw clean test -DbaseUrl=https://www.saucedemo.com/
```

WebDriverManager resolves the compatible ChromeDriver. The framework uses SauceDemo's public sample account (`standard_user` / `secret_sauce`); no private credentials are required.

## Test coverage

The TestNG suite contains 15 cases, including two Excel-driven invalid-login data rows:

| ID | Scenario |
|---|---|
| TC01 | Valid username and invalid password |
| TC02 | Invalid username and valid password |
| TC03 | Successful login and logout |
| TC04 | Product list after login |
| TC05 | Add one product to cart |
| TC06 | Add multiple products to cart |
| TC07 | Remove a product from the products page |
| TC08 | Verify selected product details |
| TC09 | Sort products A-Z |
| TC10 | Sort products by price low-to-high |
| TC11 | Navigate to cart and verify selected product |
| TC12 | Continue shopping from cart |
| TC13 | Complete checkout |
| TC14 | Reject checkout with empty mandatory fields |
| TC15 | Verify order summary items and totals |

Logout is verified as part of TC03 so the suite remains at 15 cases.

## Excel test data

The invalid-login TestNG data provider reads `LoginData.xlsx` with Apache POI. On the first test run, the framework creates a starter workbook at `target/test-data/LoginData.xlsx` if it is missing. The `Login` worksheet has the columns `caseId`, `username`, `password`, and `expectedError`. Edit the workbook to vary negative-login data; `target/` is generated output and is ignored by Git.

## Project structure

```text
src/
	main/java/
		base/       WebDriver lifecycle and test setup
		pages/      Login, products, product details, cart, checkout, navigation
		utils/      Explicit waits, Excel data, screenshot capture
	test/java/
		listeners/  TestNG / Extent Reports listener
		tests/      Login, product, cart, and checkout scenarios
testng.xml      Suite registration and report listener
.github/workflows/selenium-tests.yml
```

## Reports and artifacts

- Surefire / TestNG results: `target/surefire-reports/`
- Extent HTML report: `target/extent-reports/ExtentReport.html`
- Failure screenshots: `target/screenshots/`
- Readable browser and test progress messages are printed to the console through SLF4J and Logback.

Log entries describe user-level actions such as signing in, adding an item, or completing checkout. Passwords are never written to the logs.

GitHub Actions runs the suite on pushes and pull requests to `main` or `master`, and uploads reports/screenshots as workflow artifacts.

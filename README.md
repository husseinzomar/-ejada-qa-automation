
# EJADA QA Automation Framework

## Project Overview

A Java-based test automation framework developed for the
EJADA technical assessment, covering Web UI, REST API,
and Android mobile application testing.

The framework focuses on maintainability, reusable components,
data-driven testing, cross-browser compatibility, and reliable
test execution.

## Technology Stack

| Technology | Version |
|------------|---------|
| Java | 17 |
| Maven | 3.9.9 |
| Selenium WebDriver | 4.27.0 |
| Cucumber | 7.20.1 |
| JUnit 5 | 5.11.0 |
| REST Assured | 5.5.5 |
| Appium Java Client | 9.4.0 |
| Appium Server | 3.9.1 |
| UiAutomator2 | 6.9.3 |
| Maven Surefire | 3.3.0 |

## Framework Features

- Page Object Model (POM)
- Behavior-Driven Development (BDD)
- Cucumber and Gherkin scenarios
- Data-driven testing using external CSV files
- Cross-browser testing with Chrome and Firefox
- Parallel execution with two Cucumber workers
- Scenario-level WebDriver lifecycle management
- Explicit waits for UI synchronization
- Dynamic product selection based on price
- REST API authentication and CRUD validation
- Android mobile testing using Appium
- Centralized configuration management
- HTML, JSON, XML and text test reports

## Project Structure

```text
ejada-automation/
├── pom.xml
├── README.md
├── .gitignore
├── apps/
├── reports/
│   ├── chrome/
│   ├── firefox/
│   ├── api/
│   └── mobile/
└── src/test/
    ├── java/com/hussein/qa/
    │   ├── api/
    │   ├── config/
    │   ├── context/
    │   ├── driver/
    │   ├── mobile/
    │   │   ├── driver/
    │   │   ├── pages/
    │   │   └── tests/
    │   ├── models/
    │   ├── pages/
    │   ├── runners/
    │   ├── steps/
    │   └── utils/
    └── resources/
        ├── config/
        ├── features/
        ├── testdata/
        └── junit-platform.properties
```

## Test Coverage

### Web UI Testing

Application: https://www.saucedemo.com/

#### Login Scenarios

- Invalid username
- Invalid password
- Empty username
- Empty password
- Successful login

Invalid login scenarios use four external CSV test data
sets and validate the corresponding error messages.

#### Checkout Scenario

- Log in using valid credentials.
- Verify the products page.
- Dynamically identify the two most expensive products.
- Add the selected products to the cart.
- Verify product names and prices.
- Proceed to checkout.
- Complete customer information.
- Verify the checkout overview.
- Validate the item subtotal before tax.
- Verify the checkout overview URL.
- Complete the order.
- Validate the confirmation and dispatch messages.

### API Testing

Application: https://simple-books-api.click

The API tests cover:

- GET: API status and book retrieval.
- POST: Access token registration and order creation.
- PATCH: Order updates.
- DELETE: Order removal.
- Response status code validation.
- Response body validation.
- Dynamic test data generation.
- Order cleanup and deletion verification.

### Mobile Testing

Application: Sauce Labs Sample Mobile App 2.7.1

- Application launch verification.
- Successful login and products screen validation.
- Invalid login and error message validation.

Mobile tests were executed on a physical Android 16
device using Appium and UiAutomator2.

## Prerequisites

- Java Development Kit (JDK) 17
- Apache Maven
- Google Chrome
- Mozilla Firefox
- Internet connection

For mobile testing:

- A compatible Node.js installation and npm
- Android SDK and Platform Tools
- Appium Server
- UiAutomator2 driver
- Android device or emulator
- USB debugging enabled for physical devices

## Configuration

Configuration file:

`src/test/resources/config/config.properties`

```properties
browser=chrome
base.url=https://www.saucedemo.com/
timeout=10

api.base.url=https://simple-books-api.click

mobile.server.url=http://127.0.0.1:4723
mobile.device.name=Android
mobile.platform.name=Android
mobile.automation.name=UiAutomator2
mobile.app.path=apps/SauceLabs.apk
mobile.app.wait.activity=com.swaglabsmobileapp.MainActivity
```

Change the browser property to `chrome` or `firefox`
to select the desired browser.

## Running the Tests

Run all commands from the project root.

### Compile the Project

```bash
mvn clean test-compile
```

### Run Web Tests

```bash
mvn test "-Dtest=TestRunner"
```

To run the tests on Firefox, change `browser=firefox`
in the configuration file and repeat the command.

### Run API Tests

```bash
mvn test "-Dtest=BooksApiTest,OrdersApiTest"
```

### Set Up Mobile Testing

Install Appium and the UiAutomator2 driver:

```bash
npm install -g appium@3.9.1
appium driver install uiautomator2@6.9.3
appium driver list --installed
```

Configure ANDROID_HOME and add Android SDK platform-tools
to the system PATH.

Download the required APK from:

https://github.com/saucelabs/sample-app-mobile/releases/download/2.7.1/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk

Create an `apps` directory in the project root and save
the downloaded APK as:

```text
apps/SauceLabs.apk
```

The APK is intentionally excluded from version control.

Verify the Android connection:

```bash
adb devices -l
```

Start the Appium server:

```bash
appium --address 127.0.0.1 --port 4723
```

Keep the server running and execute the mobile tests
from another terminal:

```bash
mvn test "-Dtest=MobileLoginTest"
```

## Parallel Execution

Cucumber scenarios are configured to run in parallel
using two workers.

Configuration file:

`src/test/resources/junit-platform.properties`

```properties
cucumber.execution.parallel.enabled=true
cucumber.execution.parallel.config.strategy=fixed
cucumber.execution.parallel.config.fixed.parallelism=2
cucumber.execution.parallel.config.fixed.max-pool-size=2
```

Mobile tests run sequentially to avoid competing
sessions on the same Android device.

## Test Execution Results

Validated on November 30, 2026.

| Test Suite | Executed | Passed | Failed |
|------------|----------|--------|--------|
| Web - Chrome | 6 | 6 | 0 |
| Web - Firefox | 6 | 6 | 0 |
| REST API | 8 | 8 | 0 |
| Android Mobile | 3 | 3 | 0 |
| Total | 23 | 23 | 0 |

**Pass rate: 100% across the recorded executions.**

## Test Reports

Recorded execution reports are included in:

- [Chrome Report](reports/chrome/cucumber-report.html)
- [Firefox Report](reports/firefox/cucumber-report.html)
- [API Reports](reports/api/)
- [Mobile Reports](reports/mobile/)

New Cucumber reports are generated at:

```text
target/cucumber-report.html
target/cucumber-report.json
```

JUnit and API/mobile execution reports are generated at:

```text
target/surefire-reports/
```

Local environment properties have been removed from the
archived Surefire XML reports for privacy.

## Troubleshooting

### Android Device Not Detected

- Verify USB debugging is enabled.
- Confirm the device appears in `adb devices`.
- Reconnect the USB cable if necessary.
- Accept the Android USB debugging authorization prompt.

### Appium Connection Issues

- Verify that the Appium server is running.
- Confirm that the UiAutomator2 driver is installed.
- Ensure the Android device remains connected.
- Check the Appium server logs.

## Limitations

- Mobile coverage currently targets Android only.
- Tests require access to external demo applications.
- Mobile execution requires a connected Android device
  or a properly configured emulator.
- Web, API and mobile suites are executed separately
  to support independent test environments.

## Author

Hussein Abdullah Alzamar

QA Automation Engineer

Developed for the EJADA technical assessment.

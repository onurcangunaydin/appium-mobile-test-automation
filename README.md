# Akakce Mobile Test Automation

End-to-end mobile test automation framework for the [Akakce](https://www.akakce.com) Android & iOS application, built with **Appium**, **Cucumber BDD**, and the **Page Factory Pattern**.

## Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| **Java** | 21 | Programming language |
| **Appium Java Client** | 10.0.0 | Mobile automation library |
| **Selenium** | 4.40.0 | WebDriver API (transitive via Appium) |
| **Cucumber** | 7.15.0 | BDD framework (Gherkin syntax) |
| **TestNG** | 7.9.0 | Test runner & suite management |
| **PicoContainer** | - | Dependency injection for step definitions |
| **Maven** | - | Build & dependency management |
| **UiAutomator2** | - | Android automation engine |
| **XCUITest** | - | iOS automation engine (planned) |

## Design Patterns

### Page Object Model (POM)
Each screen in the app is represented by a dedicated Page class. Pages encapsulate locators and screen-specific actions, keeping test logic separate from UI interaction details.

### Page Factory with Appium Annotations
Locators are declared using **`@AndroidFindBy`** and **`@iOSXCUITFindBy`** annotations instead of raw `By` locators. The `AppiumFieldDecorator` initializes all annotated `WebElement` fields automatically, and resolves the correct locator at runtime based on the active platform.

```java
@AndroidFindBy(id = "searchTextView")
@iOSXCUITFindBy(accessibility = "PLACEHOLDER_SEARCH_BOX")
private WebElement searchBox;
```

### Cross-Platform Support
A single test codebase supports both Android and iOS. Platform-specific behavior is handled in `BasePage` helper methods (`pressSearchKey`, `swipeDown`, `scrollTo`), while page classes remain platform-agnostic through dual annotations.

## Project Structure

```
akakce-mobile-test/
├── android.xml                    # TestNG suite - Android config
├── ios.xml                        # TestNG suite - iOS config
├── parallel-suite.xml             # TestNG suite - parallel execution
├── pom.xml                        # Maven dependencies & build config
└── src/test/
    ├── java/com/akakce/mobile/
    │   ├── context/
    │   │   └── TestContext.java           # Shared state (driver, platform)
    │   ├── pages/
    │   │   ├── BasePage.java             # Abstract base - common helpers
    │   │   ├── WelcomePage.java          # Welcome / onboarding screen
    │   │   ├── HomePage.java             # Home screen with search
    │   │   ├── SearchResultPage.java     # Product listing & sort/filter
    │   │   ├── FilterPage.java           # Filter options (e.g., 4K)
    │   │   ├── ProductDetailPage.java    # Product detail screen
    │   │   └── SellerPage.java           # Seller / vendor screen
    │   ├── runners/
    │   │   ├── AndroidTestRunner.java    # Cucumber runner for Android
    │   │   └── IOSTestRunner.java        # Cucumber runner for iOS
    │   ├── stepdefinitions/
    │   │   ├── Hooks.java                # Before/After hooks (driver setup/teardown)
    │   │   ├── WelcomeStepDefinitions.java
    │   │   ├── SearchStepDefinitions.java
    │   │   ├── FilterStepDefinitions.java
    │   │   ├── ProductStepDefinitions.java
    │   │   └── VerificationStepDefinitions.java
    │   └── utils/
    │       ├── ConfigReader.java         # Reads config.properties
    │       ├── DriverManager.java        # Appium driver creation
    │       └── Platform.java             # ANDROID / IOS enum
    └── resources/
        ├── config.properties             # Appium server URL, timeouts
        └── features/
            └── akakce_search.feature     # Gherkin test scenarios
```

## Key Components

### BasePage
Abstract base class providing reusable helpers for all pages:

| Method | Description |
|---|---|
| `click(element)` | Waits for clickable, then clicks |
| `sendKeys(element, text)` | Clears and types text |
| `getText(element)` | Waits for visible, returns text |
| `pressSearchKey()` | Android: IME `performEditorAction("search")`, iOS: `Keys.RETURN` |
| `scrollTo(By)` | Scrolls down until element is found (uses `implicitlyWait(ZERO)` for speed) |
| `scrollAndClick(WebElement)` | Scroll + click for Page Factory proxy elements (re-inits decorator with short timeout) |
| `swipeDown()` | Platform-aware scroll gesture |

### TestContext
Shared state object injected via PicoContainer into all step definitions and pages. Holds the `AppiumDriver` instance and current `Platform`.

### DriverManager
Creates the Appium driver with platform-specific capabilities. Supports launching an already-installed app via `appPackage`/`appActivity` (no APK path required).

## Test Scenario

```gherkin
Feature: Akakce Product Search and Filtering

  Scenario: User searches for Laptop, applies filters, and navigates to seller
    Given the application is launched
    And the user continues without registering
    When "Laptop" is typed into the search box
    And the Filter button is clicked
    And the 4K option is selected
    And the Show Products button is clicked
    And the Highest Price sorting is selected
    And the 10th product is clicked
    And the Go to Product button is clicked
    Then the Go to Seller button is displayed
```

## Prerequisites

- Java 21+
- Maven
- Appium Server 2.x (`npm install -g appium`)
- UiAutomator2 driver (`appium driver install uiautomator2`)
- Android device/emulator (or iOS device with XCUITest driver)

## Running Tests

**Start Appium server:**
```bash
appium
```

**Run Android tests:**
```bash
mvn clean test -DsuiteXmlFile=android.xml
```

**Run iOS tests:**
```bash
mvn clean test -DsuiteXmlFile=ios.xml
```

**Run from IDE:**
Right-click `android.xml` or `ios.xml` in IntelliJ IDEA and select "Run".

## Configuration

### android.xml
```xml
<parameter name="platform" value="ANDROID"/>
<parameter name="deviceName" value="Samsung"/>
<parameter name="udid" value="R5CXB14QYGD"/>
<parameter name="appPackage" value="com.akakce.akakce"/>
<parameter name="appActivity" value="com.akakce.akakce.ui.splash.SplashActivity"/>
<parameter name="automationName" value="UiAutomator2"/>
```

### config.properties
```properties
appium.server.url=http://127.0.0.1:4723
explicit.wait.timeout=15
```

## RecyclerView Scroll Strategy

Scrolling through `RecyclerView` on Android is handled with a **unique product name tracking** approach to overcome view recycling:

1. Find all visible `card` elements
2. Extract each card's product `name` text as a unique identifier
3. Track seen products in a `LinkedHashSet` (no duplicates across scroll overlaps)
4. Click when the target index is reached

This is more reliable than `UiScrollable.getChildByInstance()` which fails when target elements are not direct children of the scrollable container.

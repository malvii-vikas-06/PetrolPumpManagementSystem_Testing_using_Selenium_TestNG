<div align="center">

# ⛽ Petrol Pump Management System

### Automated Functional & CRUD Testing Using Selenium and TestNG

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=20&pause=1000&color=2EA44F&center=true&vCenter=true&width=800&lines=Petrol+Pump+Management+System;Selenium+WebDriver+Automation;TestNG+Functional+Testing;14+Test+Cases+Successfully+Passed;Complete+CRUD+Testing" alt="Typing animation"/>

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-Testing-red?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven)
![Eclipse](https://img.shields.io/badge/Eclipse-IDE-2C2255?style=for-the-badge&logo=eclipseide)

![Tests](https://img.shields.io/badge/Tests-14-brightgreen?style=flat-square)
![Passed](https://img.shields.io/badge/Passed-14-success?style=flat-square)
![Failed](https://img.shields.io/badge/Failed-0-red?style=flat-square)
![Pass Rate](https://img.shields.io/badge/Pass%20Rate-100%25-success?style=flat-square)
![Build](https://img.shields.io/badge/Build-Success-brightgreen?style=flat-square)

---

### 🌐 Live Application

[![Visit Website](https://img.shields.io/badge/Launch-Live%20Website-00C7B7?style=for-the-badge&logo=netlify&logoColor=white)](https://petrolpumpmanagement1.netlify.app/)

[![Documentation](https://img.shields.io/badge/Project-Documentation-blue?style=for-the-badge&logo=readthedocs&logoColor=white)](docs/Petrol_Pump_Management_Selenium_TestNG_Sprint_3_Vikas_Madanlal_Malviya.pdf)

</div>

---

## 📌 Project Overview

The **Petrol Pump Management System** is a web-based application designed to manage fuel stock, fuel sales, purchases, expenses, transaction history and daily sales reports.

This project demonstrates automated functional testing using **Selenium WebDriver, TestNG, Java and Maven**.

Selenium performs operations on the website automatically, while TestNG verifies whether the actual results match the expected results.

This project was developed as part of my **Sprint 3 Software Testing Training**.

---

## 🎯 Project Objectives

- Automate website functionality using Selenium WebDriver.
- Implement positive and negative login testing.
- Perform complete CRUD testing.
- Verify fuel stock updates.
- Validate fuel sale and purchase calculations.
- Handle browser alerts and multiple windows.
- Perform browser navigation and keyboard operations.
- Verify data retention after logout and re-login.
- Generate automated testing results using TestNG and Maven.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|------------|---------|
| ☕ Java | Automation programming language |
| 🌐 Selenium WebDriver | Browser automation |
| 🧪 TestNG | Test execution and assertions |
| 📦 Apache Maven | Dependency and build management |
| 💻 Eclipse IDE | Development environment |
| 🌍 Google Chrome | Browser testing |
| HTML | Website structure |
| CSS | Website styling |
| JavaScript | Website functionality |
| Local Storage | Browser-based data persistence |
| Netlify | Website hosting |
| Git & GitHub | Version control |

---

## 🏗️ System Architecture

```mermaid
flowchart TD
    A[Apache Maven] --> B[TestNG]
    B --> C[PetrolPumpTest.java]
    C --> D[PetrolPumpp.java]
    D --> E[Selenium WebDriver]
    E --> F[Google Chrome]
    F --> G[Petrol Pump Website]
    G --> H[Browser Local Storage]
    G --> I[Actual Results]
    I --> J[TestNG Assertions]
    J --> K[Test Execution Report]
    style K fill:#238636,color:#ffffff
```

### How It Works

1. Maven manages project dependencies.
2. TestNG starts the automated test cases.
3. PetrolPumpTest.java calls Selenium methods.
4. PetrolPumpp.java performs browser operations.
5. Selenium interacts with the website.
6. TestNG verifies the actual results.
7. Maven generates the final testing report.

---

## 📂 Project Structure

```text
PetrolPumpManagementSystem_Testing_using_Selenium_TestNG/
│
├── docs/
│   └── Petrol_Pump_Management_Selenium_TestNG_Sprint_3_Vikas_Madanlal_Malviya.pdf
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── main/
│   │               └── PetrolPumpp.java
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── test/
│                   └── PetrolPumpTest.java
│
├── .gitignore
├── pom.xml
└── README.md
```

### File Description

| File | Responsibility |
|------|----------------|
| PetrolPumpp.java | Contains reusable Selenium WebDriver methods |
| PetrolPumpTest.java | Contains 14 automated TestNG test cases |
| pom.xml | Maintains Maven dependencies and configuration |
| .gitignore | Excludes unnecessary generated files |
| docs/ | Contains detailed project documentation |
| README.md | Explains the project and its functionality |

---

## 🔄 Automated Testing Workflow

```mermaid
flowchart TD
    A[Open Browser] --> B[Invalid Login Testing]
    B --> C[Valid Login Testing]
    C --> D[View Fuel Stock]
    D --> E[Update Fuel Stock]
    E --> F[Record Fuel Sale]
    F --> G[Record Fuel Purchase]
    G --> H[Create Expense]
    H --> I[Read Expense]
    I --> J[Update Expense]
    J --> K[Delete Expense]
    K --> L[Transaction History]
    L --> M[Daily Sales Report]
    M --> N[Browser Navigation]
    N --> O[Keyboard Login and Data Verification]
    O --> P[Logout and Close Browser]
    P --> Q[Build Success]
    style Q fill:#238636,color:#ffffff
```

The browser remains open throughout the main testing workflow instead of opening a new session for every test case.

---

## 🧪 Automated Test Cases

| Test ID | Test Case | Expected Result | Status |
|---------|-----------|-----------------|--------|
| TC_001 | Invalid Login | Error message displayed | ✅ PASS |
| TC_002 | Valid Login | Dashboard displayed | ✅ PASS |
| TC_003 | View Fuel Stock | Fuel quantities displayed | ✅ PASS |
| TC_004 | Update Fuel Stock | Petrol stock updated to 6,000 L | ✅ PASS |
| TC_005 | Fuel Sale | Correct bill and remaining stock | ✅ PASS |
| TC_006 | Fuel Purchase | Purchase recorded and stock increased | ✅ PASS |
| TC_007 | Create Expense | Expense added successfully | ✅ PASS |
| TC_008 | Read Expense | Expense details displayed | ✅ PASS |
| TC_009 | Update Expense | Amount updated to Rs. 800 | ✅ PASS |
| TC_010 | Delete Expense | Expense removed successfully | ✅ PASS |
| TC_011 | Transaction History | Both fuel sales displayed | ✅ PASS |
| TC_012 | Daily Report | Report window opens with correct title | ✅ PASS |
| TC_013 | Navigation | Back, forward and refresh operations | ✅ PASS |
| TC_014 | Keyboard Login and Logout | Saved stock verified after re-login | ✅ PASS |

**Total Test Cases: 14**

**Successfully Passed: 14**

---

## 🔐 1. Login Testing

### Positive Testing

Correct demo credentials:

| Field | Value |
|-------|-------|
| Username | admin |
| Password | 1234 |

Expected Result:

- Successful login.
- Dashboard becomes visible.

### Negative Testing

| Field | Value |
|-------|-------|
| Username | wrong |
| Password | 1111 |

Expected Result:

```text
Invalid Login! Check your username and password.
```

Both login scenarios passed successfully.

---

## ⛽ 2. Fuel Stock Testing

Initial fuel stock:

| Fuel Type | Initial Stock | Selling Price |
|-----------|---------------|---------------|
| Petrol | 5,000 L | Rs. 105/L |
| Diesel | 4,000 L | Rs. 95/L |

The petrol stock is updated to **6,000 litres** before performing further operations.

---

## 💰 3. Fuel Sale Testing

A customer purchases 10 litres of petrol.

```text
BILL NO: 1
Fuel Type: Petrol
Quantity: 10 L
Rate: Rs. 105/L
-------------------------
Total Amount: Rs. 1,050
```

### Calculation

```text
Total Amount = Quantity × Rate
             = 10 × 105
             = Rs. 1,050

Remaining Stock = 6,000 - 10
                = 5,990 L
```

TestNG verifies the generated bill and remaining fuel quantity.

---

## 🚛 4. Fuel Purchase Testing

| Particular | Value |
|------------|-------|
| Supplier | ABC Supplier |
| Fuel Type | Diesel |
| Quantity | 100 L |
| Purchase Rate | Rs. 90/L |
| Total Amount | Rs. 9,000 |

### Calculation

```text
Purchase Amount = 100 × 90
                = Rs. 9,000

Updated Diesel Stock = 4,000 + 100
                     = 4,100 L
```

---

## 🔁 5. CRUD Testing

CRUD stands for **Create, Read, Update and Delete**.

All four operations are performed on the same expense record.

```mermaid
flowchart LR
    A[Create Expense] --> B[Read Expense]
    B --> C[Update Expense]
    C --> D[Delete Expense]
    style A fill:#238636,color:#ffffff
    style B fill:#0969da,color:#ffffff
    style C fill:#bf8700,color:#ffffff
    style D fill:#cf222e,color:#ffffff
```

| Operation | Action | Actual Result |
|-----------|--------|---------------|
| 🟢 CREATE | Add Staff Food expense | Rs. 500 created |
| 🔵 READ | Search Staff Food | Record displayed |
| 🟡 UPDATE | Edit expense amount | Rs. 800 updated |
| 🔴 DELETE | Delete expense | Record removed |

![CRUD](https://img.shields.io/badge/CRUD-4%2F4%20Passed-success?style=for-the-badge)

---

## 📊 6. Transaction History

The system records two petrol sale transactions during testing.

| Bill No. | Fuel | Quantity | Rate | Total |
|----------|------|----------|------|-------|
| 1 | Petrol | 10 L | Rs. 105 | Rs. 1,050 |
| 2 | Petrol | 5 L | Rs. 105 | Rs. 525 |
| **Total** | | **15 L** | | **Rs. 1,575** |

---

## 💾 7. Data Persistence

The website stores business records using browser Local Storage.

The Selenium automation uses a dedicated Chrome profile to support retaining saved website data.

```java
ChromeOptions options = new ChromeOptions();

options.addArguments(
    "--user-data-dir=C:/Selenium/PetrolPumpProfile"
);

driver = new ChromeDriver(options);
```

### Improvements Over the Previous Version

| Previous Version | Updated Version |
|------------------|-----------------|
| Browser opened for every test | One main browser session |
| Repeated login operations | Continuous authenticated workflow |
| Temporary browser profile | Dedicated browser profile |
| Independent expense records | One expense CRUD lifecycle |
| Stock reset between tests | Stock carried forward |
| No re-login stock verification | Retained stock verified |

Data retention after page refresh and logout/login was successfully checked. Persistence after completely closing and reopening Chrome requires separate verification.

---

## 📈 Fuel Stock Visualization

```mermaid
flowchart LR
    A[Initial Petrol: 5000 L] --> B[Updated: 6000 L]
    B --> C[Sale 10 L: 5990 L]
    C --> D[Sale 5 L: 5985 L]
    style D fill:#238636,color:#ffffff
```

```mermaid
flowchart LR
    A[Initial Diesel: 4000 L] --> B[Purchase: 100 L]
    B --> C[Final Diesel: 4100 L]
    style C fill:#0969da,color:#ffffff
```

### Final Observed Data

| Particular | Final Result |
|------------|--------------|
| Petrol Stock | **5,985 L** |
| Diesel Stock | **4,100 L** |
| New Sales | **Rs. 1,575** |
| New Fuel Purchases | **Rs. 9,000** |
| Sale Transactions | **2** |
| Test Expense | Successfully Deleted |

---

## 🌐 Selenium Concepts Covered

| Concept | Method Used | Status |
|---------|-------------|--------|
| Text Input | sendKeys() | ✅ |
| Reading Text | getText() | ✅ |
| Clear Input | clear() | ✅ |
| Button Interaction | click() | ✅ |
| Checkbox | click() / isSelected() | ✅ |
| Dropdown | Select | ✅ |
| Keyboard | Keys.TAB, Keys.ENTER | ✅ |
| Back Navigation | navigate().back() | ✅ |
| Forward Navigation | navigate().forward() | ✅ |
| Refresh | navigate().refresh() | ✅ |
| Maximize Window | manage().window().maximize() | ✅ |
| Minimize Window | manage().window().minimize() | ✅ |
| Window Handling | getWindowHandle() | ✅ |
| Multiple Windows | getWindowHandles() | ✅ |
| Window Switching | switchTo().window() | ✅ |
| Alert Handling | switchTo().alert().accept() | ✅ |
| Browser Closure | quit() | ✅ |

---

## 🧩 TestNG Concepts Covered

### BeforeClass

Opens the browser once before the test class starts.

```java
@BeforeClass
public void setup() throws InterruptedException {
    pump = new PetrolPumpp();
    pump.openWebsite();
}
```

### Test

Identifies a method as an automated test case.

```java
@Test(priority = 1)
public void invalidLogin() throws InterruptedException {
    pump.login("wrong", "1111");
    Assert.assertTrue(
        pump.loginMessage().contains("Invalid Login")
    );
}
```

### Assertions

Checks whether actual and expected results match.

```java
Assert.assertEquals(actual, expected);
Assert.assertTrue(condition);
Assert.assertFalse(condition);
```

### Test Dependencies

Ensures that the required previous test has passed.

```java
@Test(priority = 5, dependsOnMethods = "updateStock")
```

### AfterClass

Closes the browser after all test cases are completed.

```java
@AfterClass(alwaysRun = true)
public void closeBrowser() throws InterruptedException {
    if (pump != null) {
        pump.closeWebsite();
    }
}
```

The code snippets above are simplified examples. Refer to the Java source files for the complete implementation.

---

## 📋 Test Execution Results

<div align="center">

![Total Tests](https://img.shields.io/badge/TOTAL%20TESTS-14-blue?style=for-the-badge)
![Passed](https://img.shields.io/badge/PASSED-14-success?style=for-the-badge)
![Failures](https://img.shields.io/badge/FAILURES-0-red?style=for-the-badge)
![Errors](https://img.shields.io/badge/ERRORS-0-orange?style=for-the-badge)
![Skipped](https://img.shields.io/badge/SKIPPED-0-yellow?style=for-the-badge)

### Test Pass Percentage: 100%

![Progress](https://progress-bar.xyz/100/?title=Tests%20Passed&width=400&color=238636)

</div>

| Result | Value |
|--------|-------|
| Total Tests | 14 |
| Passed | 14 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Test Suite Duration | 142.7 seconds |
| Total Maven Time | 2 minutes 24 seconds |
| Build Status | SUCCESS |
| Execution Date | 17 December 2026 |

These results are from the recorded successful project execution.

---

## ⏱️ Execution Time Comparison

```text
Previous Version  ████████████████████  6 min 17 sec

Updated Version   ████████              2 min 24 sec
```

The updated continuous browser workflow reduced the observed total execution time by approximately **62%** compared to the earlier run.

This is a comparison of recorded executions, not a controlled performance benchmark.

---

## 🖥️ Sample Console Output

```text
Title: Petrol Pump Management System

Invalid Login Test Passed
Valid Login Test Passed

Petrol Stock: 5,000 L
Diesel Stock: 4,000 L

View Stock Test Passed
Update Stock Test Passed
Fuel Sale Test Passed
Fuel Purchase Test Passed

Create Expense Test Passed
Read Expense Test Passed
Update Expense Test Passed
Delete Expense Test Passed

Transaction History Test Passed
Daily Report Test Passed
Navigation Test Passed

----- FINAL SAVED DATA -----

Final Petrol Stock: 5,985 L
Final Diesel Stock: 4,100 L

Data Retained Successfully
Logout Test Passed

[INFO] Tests run: 14
Failures: 0
Errors: 0
Skipped: 0

[INFO] BUILD SUCCESS
[INFO] Total time: 02:24 min
```

---

## 🚀 Installation and Execution

### Prerequisites

- Java JDK 17 or compatible newer version
- Eclipse IDE
- Apache Maven
- Google Chrome
- Internet connection

### Step 1: Clone the Repository

```bash
git clone https://github.com/malvii-vikas-06/PetrolPumpManagementSystem_Testing_using_Selenium_TestNG.git
```

### Step 2: Open Project Folder

```bash
cd PetrolPumpManagementSystem_Testing_using_Selenium_TestNG
```

### Step 3: Import into Eclipse

```text
File
  → Import
    → Maven
      → Existing Maven Projects
        → Select Project Folder
          → Finish
```

### Step 4: Execute Tests

```bash
mvn clean test
```

To execute the PetrolPumpTest class:

```bash
mvn clean test -Dtest=PetrolPumpTest
```

### Step 5: View Test Reports

After execution, check:

```text
target/surefire-reports/
```

> Use a dedicated testing browser profile. Existing saved records may affect repeat runs. The suite was demonstrated using the observed initial stock values and demo fuel prices.

---

## 📄 Project Documentation

Detailed project documentation includes:

- Project overview
- Functional requirements
- Technology stack
- System architecture
- Class design
- Project folder structure
- CRUD operations
- Detailed test cases
- Expected and actual results
- Console output
- Test execution summary
- Testing calculations
- Project limitations
- Future enhancements

[📥 View Project Documentation](docs/Petrol_Pump_Management_Selenium_TestNG_Sprint_3_Vikas_Madanlal_Malviya.pdf)

---

## ⚠️ Current Limitations

- Data is stored locally in the browser.
- The application does not use a centralized database.
- Fixed Thread.sleep() delays are used for demonstration.
- Tests share browser state and depend on previous operations.
- Repeated runs may require dynamic expense IDs and controlled initial data.
- Security, performance and complete boundary testing are outside the current scope.

---

## 🔮 Future Enhancements

- [ ] Implement explicit waits using WebDriverWait.
- [ ] Add data-driven testing with TestNG DataProvider.
- [ ] Implement Page Object Model.
- [ ] Capture screenshots on test failure.
- [ ] Generate enhanced HTML reports.
- [ ] Perform cross-browser testing.
- [ ] Add database integration.
- [ ] Implement CI/CD using GitHub Actions.
- [ ] Expand negative and boundary value test cases.

---

## 👨‍💻 Developer

<div align="center">

### Vikas Madanlal Malviya

**B.Sc. Computer Science Student | Aspiring Software Tester**

[![GitHub](https://img.shields.io/badge/GitHub-malvii--vikas--06-181717?style=for-the-badge&logo=github)](https://github.com/malvii-vikas-06)

[![Portfolio](https://img.shields.io/badge/Visit-Portfolio-blue?style=for-the-badge&logo=googlechrome)](https://malvii-vikas-06.github.io/)

</div>

---

<div align="center">

### ⭐ Thank You for Visiting My Project

If you found this project useful, consider giving it a star!

**Developed for learning and demonstrating Software Testing, Selenium and TestNG.**

![Made With Java](https://img.shields.io/badge/Made%20with-Java-orange?style=flat-square)
![Testing](https://img.shields.io/badge/Automation-Testing-success?style=flat-square)
![Sprint](https://img.shields.io/badge/Project-Sprint%203-blue?style=flat-square)

</div>

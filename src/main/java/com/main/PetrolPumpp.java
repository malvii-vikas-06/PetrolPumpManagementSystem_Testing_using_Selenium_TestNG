package com.main;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class PetrolPumpp {
    private WebDriver driver;

    // Open Website
    public void openWebsite() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=C:/Selenium/PetrolPumpProfile");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://petrolpumpmanagement1.netlify.app/");
        Thread.sleep(3000);
        System.out.println("Title: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());
    }

    // Login Method
    public void login(String username, String password) throws InterruptedException {
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(username);
        Thread.sleep(1500);
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);
        Thread.sleep(1500);
        driver.findElement(By.id("loginButton")).click();
        Thread.sleep(2000);
    }

    // Check Login Status
    public boolean loginStatus() {
        return driver.findElement(By.id("dashboard")).isDisplayed();
    }

    // Get Invalid Login Message
    public String loginMessage() {
        return driver.findElement(By.id("loginMessage")).getText();
    }

    // Open Menu
    public void openPage(String menu) throws InterruptedException {
        driver.findElement(By.id(menu)).click();
        Thread.sleep(2000);
    }

    // View Petrol Stock
    public String viewPetrolStock() {
        return driver.findElement(By.id("petrolStock")).getText();
    }

    // View Diesel Stock
    public String viewDieselStock() {
        return driver.findElement(By.id("dieselStock")).getText();
    }

    // Update Fuel Stock
    public void updateStock() throws InterruptedException {
        openPage("navUpdate");
        Select fuel = new Select(driver.findElement(By.id("updateFuel")));
        fuel.selectByVisibleText("Petrol");
        Select type = new Select(driver.findElement(By.id("updateType")));
        type.selectByValue("stock");
        driver.findElement(By.id("updateValue")).clear();
        driver.findElement(By.id("updateValue")).sendKeys("6000");
        Thread.sleep(1500);
        driver.findElement(By.id("updateStockButton")).click();
        Thread.sleep(2000);
        openPage("navStock");
    }

    // Record Fuel Sale
    public String fuelSale(String quantity) throws InterruptedException {
        openPage("navSale");
        Select fuel = new Select(driver.findElement(By.id("saleFuel")));
        fuel.selectByVisibleText("Petrol");
        driver.findElement(By.id("saleQuantity")).clear();
        driver.findElement(By.id("saleQuantity")).sendKeys(quantity);
        Thread.sleep(1500);
        driver.findElement(By.id("recordSaleButton")).click();
        Thread.sleep(3000);
        return driver.findElement(By.id("customerBill")).getText();
    }

    // Add Fuel Purchase
    public String fuelPurchase() throws InterruptedException {
        openPage("navPurchase");
        driver.findElement(By.id("supplierName")).clear();
        driver.findElement(By.id("supplierName")).sendKeys("ABC Supplier");
        Thread.sleep(1500);
        Select fuel = new Select(driver.findElement(By.id("purchaseFuel")));
        fuel.selectByVisibleText("Diesel");
        Thread.sleep(1500);
        driver.findElement(By.id("purchaseQuantity")).clear();
        driver.findElement(By.id("purchaseQuantity")).sendKeys("100");
        Thread.sleep(1500);
        driver.findElement(By.id("purchaseRate")).clear();
        driver.findElement(By.id("purchaseRate")).sendKeys("90");
        Thread.sleep(1500);
        driver.findElement(By.id("addPurchaseButton")).click();
        Thread.sleep(3000);
        return driver.findElement(By.id("purchaseTable")).getText();
    }

    // CREATE Expense
    public String addExpense() throws InterruptedException {
        openPage("navExpense");
        driver.findElement(By.id("expenseDescription")).clear();
        driver.findElement(By.id("expenseDescription")).sendKeys("Staff Food");
        Thread.sleep(1500);
        driver.findElement(By.id("expenseAmount")).clear();
        driver.findElement(By.id("expenseAmount")).sendKeys("500");
        Thread.sleep(1500);
        if (!driver.findElement(By.id("expensePaid")).isSelected()) {
            driver.findElement(By.id("expensePaid")).click();
        }
        Thread.sleep(1500);
        driver.findElement(By.id("addExpenseButton")).click();
        Thread.sleep(3000);
        return driver.findElement(By.id("expenseMessage")).getText();
    }

    // READ Expense
    public String readExpense() throws InterruptedException {
        driver.findElement(By.id("searchExpense")).clear();
        driver.findElement(By.id("searchExpense")).sendKeys("Staff Food");
        Thread.sleep(2000);
        return driver.findElement(By.id("expenseTable")).getText();
    }

    // UPDATE Expense
    public String updateExpense() throws InterruptedException {
        driver.findElement(By.id("editExpense-1")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("expenseAmount")).clear();
        Thread.sleep(1500);
        driver.findElement(By.id("expenseAmount")).sendKeys("800");
        Thread.sleep(1500);
        driver.findElement(By.id("addExpenseButton")).click();
        Thread.sleep(3000);
        return driver.findElement(By.id("expenseRow-1")).getText();
    }

    // DELETE Expense
    public boolean deleteExpense() throws InterruptedException {
        driver.findElement(By.id("deleteExpense-1")).click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        Thread.sleep(3000);
        return driver.findElements(By.id("expenseRow-1")).isEmpty();
    }

    // View Transaction History
    public String transactionHistory() throws InterruptedException {
        openPage("navHistory");
        return driver.findElement(By.id("transactionTable")).getText();
    }

    // Daily Report and Window Handling
    public String dailyReport() throws InterruptedException {
        openPage("navReport");
        String parent = driver.getWindowHandle();
        String title = "";
        driver.findElement(By.id("openReportButton")).click();
        Thread.sleep(3000);
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parent)) {
                driver.switchTo().window(window);
                Thread.sleep(3000);
                title = driver.getTitle();
                System.out.println("Report Title: " + title);
                System.out.println("Report URL: " + driver.getCurrentUrl());
                driver.close();
            }
        }
        driver.switchTo().window(parent);
        Thread.sleep(2000);
        return title;
    }

    // Back Navigation
    public String back() throws InterruptedException {
        driver.navigate().back();
        Thread.sleep(2000);
        return driver.getCurrentUrl();
    }

    // Forward Navigation
    public String forward() throws InterruptedException {
        driver.navigate().forward();
        Thread.sleep(2000);
        return driver.getCurrentUrl();
    }

    // Refresh Page
    public String refresh() throws InterruptedException {
        driver.navigate().refresh();
        Thread.sleep(3000);
        return driver.getCurrentUrl();
    }

    // Browser Management
    public void manageBrowser() throws InterruptedException {
        driver.manage().window().minimize();
        Thread.sleep(2000);
        driver.manage().window().maximize();
        Thread.sleep(2000);
    }

    // Login Using Keyboard Keys
    public void keyboardLogin() throws InterruptedException {
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys("admin");
        Thread.sleep(1500);
        driver.findElement(By.id("username")).sendKeys(Keys.TAB);
        Thread.sleep(1500);
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys("1234");
        Thread.sleep(1500);
        driver.findElement(By.id("password")).sendKeys(Keys.ENTER);
        Thread.sleep(2000);
    }

    // Logout Method
    public boolean logout() throws InterruptedException {
        driver.findElement(By.id("logoutButton")).click();
        Thread.sleep(3000);
        return driver.findElement(By.id("loginPage")).isDisplayed();
    }

    // Close Browser
    public void closeWebsite() throws InterruptedException {
        if (driver != null) {
            Thread.sleep(3000);
            driver.quit();
        }
    }
}
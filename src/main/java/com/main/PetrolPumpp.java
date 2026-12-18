
package com.main;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PetrolPumpp {

    private WebDriver driver;

    // Common Method for 2 Second Delay
    private void pause() throws InterruptedException {
        Thread.sleep(2000);
    }

    // Common Method to Enter Information
    private void enterText(String id, String value) throws InterruptedException {
        driver.findElement(By.id(id)).clear();
        pause();

        driver.findElement(By.id(id)).sendKeys(value);
        pause();
    }

    // Common Method to Click Buttons
    private void click(String id) throws InterruptedException {
        driver.findElement(By.id(id)).click();
        pause();
    }

    // Common Method to Get Text
    private String getText(String id) throws InterruptedException {
        String text = driver.findElement(By.id(id)).getText();
        pause();

        return text;
    }

    // Open Website
    public void openWebsite() throws InterruptedException {
        driver = new ChromeDriver();
        pause();

        driver.manage().window().maximize();
        pause();

        driver.get("https://petrolpumpmanagement1.netlify.app/");
        pause();

        System.out.println("Title: " + driver.getTitle());
        pause();

        System.out.println("URL: " + driver.getCurrentUrl());
        pause();
    }

    // Login Method
    public void login(String username, String password) throws InterruptedException {
        enterText("username", username);
        enterText("password", password);
        click("loginButton");
    }

    // Check Login Status
    public boolean loginStatus() throws InterruptedException {
        boolean status = driver.findElement(By.id("dashboard")).isDisplayed();
        pause();

        return status;
    }

    // Invalid Login Message
    public String loginMessage() throws InterruptedException {
        return getText("loginMessage");
    }

    // Open Menu
    public void openPage(String menu) throws InterruptedException {
        click(menu);
    }

    // View Petrol Stock
    public String viewPetrolStock() throws InterruptedException {
        return getText("petrolStock");
    }

    // View Diesel Stock
    public String viewDieselStock() throws InterruptedException {
        return getText("dieselStock");
    }

    // Update Fuel Stock
    public void updateStock() throws InterruptedException {
        openPage("navUpdate");

        Select fuel = new Select(driver.findElement(By.id("updateFuel")));
        fuel.selectByVisibleText("Petrol");
        pause();

        Select type = new Select(driver.findElement(By.id("updateType")));
        type.selectByValue("stock");
        pause();

        enterText("updateValue", "6000");
        click("updateStockButton");

        openPage("navStock");
    }

    // Record Fuel Sale
    public String fuelSale(String quantity) throws InterruptedException {
        openPage("navSale");

        Select fuel = new Select(driver.findElement(By.id("saleFuel")));
        fuel.selectByVisibleText("Petrol");
        pause();

        enterText("saleQuantity", quantity);
        click("recordSaleButton");

        return getText("customerBill");
    }

    // Add Fuel Purchase
    public String fuelPurchase() throws InterruptedException {
        openPage("navPurchase");

        enterText("supplierName", "ABC Supplier");

        Select fuel = new Select(driver.findElement(By.id("purchaseFuel")));
        fuel.selectByVisibleText("Diesel");
        pause();

        enterText("purchaseQuantity", "1000");
        enterText("purchaseRate", "90");

        click("addPurchaseButton");

        return getText("purchaseTable");
    }

    // CREATE Expense
    public String addExpense() throws InterruptedException {
        openPage("navExpense");

        enterText("expenseDescription", "Staff Food");
        enterText("expenseAmount", "500");

        if (!driver.findElement(By.id("expensePaid")).isSelected()) {
            click("expensePaid");
        }

        click("addExpenseButton");

        return getText("expenseMessage");
    }

    // READ Expense
    public String readExpense() throws InterruptedException {
        enterText("searchExpense", "Staff Food");

        return getText("expenseTable");
    }

    // UPDATE Expense
    public String updateExpense() throws InterruptedException {
        click("editExpense-1");

        enterText("expenseAmount", "800");
        click("addExpenseButton");

        return getText("expenseRow-1");
    }

    // DELETE Expense
    public boolean deleteExpense() throws InterruptedException {
        click("deleteExpense-1");

        driver.switchTo().alert().accept();
        pause();

        boolean deleted = driver.findElements(By.id("expenseRow-1")).isEmpty();
        pause();

        return deleted;
    }

    // View Transaction History
    public String transactionHistory() throws InterruptedException {
        openPage("navHistory");

        return getText("transactionTable");
    }

    // Daily Report and Window Handling
    public String dailyReport() throws InterruptedException {
        openPage("navReport");

        String parent = driver.getWindowHandle();
        String title = "";

        click("openReportButton");

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parent)) {
                driver.switchTo().window(window);
                pause();

                title = driver.getTitle();

                System.out.println("Report Title: " + title);
                pause();

                System.out.println("Report URL: " + driver.getCurrentUrl());
                pause();

                driver.close();
                pause();

                break;
            }
        }

        driver.switchTo().window(parent);
        pause();

        return title;
    }

    // Back Navigation
    public String back() throws InterruptedException {
        driver.navigate().back();
        pause();

        return driver.getCurrentUrl();
    }

    // Forward Navigation
    public String forward() throws InterruptedException {
        driver.navigate().forward();
        pause();

        return driver.getCurrentUrl();
    }

    // Refresh Page
    public String refresh() throws InterruptedException {
        driver.navigate().refresh();
        pause();

        return driver.getCurrentUrl();
    }

    // Browser Management
    public void manageBrowser() throws InterruptedException {
        driver.manage().window().minimize();
        pause();

        driver.manage().window().maximize();
        pause();
    }

    // Logout Method
    public boolean logout() throws InterruptedException {
        click("logoutButton");

        boolean status = driver.findElement(By.id("loginPage")).isDisplayed();
        pause();

        return status;
    }

    // Close Browser
    public void closeWebsite() throws InterruptedException {
        if (driver != null) {
            pause();
            driver.quit();
        }
    }
}

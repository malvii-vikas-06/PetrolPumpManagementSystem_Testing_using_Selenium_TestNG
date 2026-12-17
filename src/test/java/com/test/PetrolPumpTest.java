package com.test;

import com.main.PetrolPumpp;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class PetrolPumpTest {
    PetrolPumpp pump;
    int initialDieselStock;

    // Open Browser Only Once
    @BeforeClass
    public void setup() throws InterruptedException {
        pump = new PetrolPumpp();
        pump.openWebsite();
        if (pump.loginStatus()) {
            pump.logout();
        }
    }

    // Convert Stock into Number
    public int stockNumber(String stock) {
        return Integer.parseInt(stock.replaceAll("[^0-9]", ""));
    }

    // 1. Invalid Login Testing
    @Test(priority = 1)
    public void invalidLogin() throws InterruptedException {
        pump.login("wrong", "1111");
        String message = pump.loginMessage();
        Assert.assertTrue(message.contains("Invalid Login"));
        Assert.assertFalse(pump.loginStatus());
        System.out.println(message);
        System.out.println("\nInvalid Login Test Passed");
    }

    // 2. Valid Login Testing
    @Test(priority = 2)
    public void validLogin() throws InterruptedException {
        pump.login("admin", "1234");
        Assert.assertTrue(pump.loginStatus());
        System.out.println("\nValid Login Test Passed");
    }

    // 3. View Fuel Stock Testing
    @Test(priority = 3, dependsOnMethods = "validLogin")
    public void viewStock() throws InterruptedException {
        pump.openPage("navStock");
        String petrol = pump.viewPetrolStock();
        String diesel = pump.viewDieselStock();
        initialDieselStock = stockNumber(diesel);
        Assert.assertTrue(stockNumber(petrol) >= 0);
        Assert.assertTrue(initialDieselStock >= 0);
        System.out.println("Petrol Stock: " + petrol);
        System.out.println("Diesel Stock: " + diesel);
        System.out.println("\nView Stock Test Passed");
    }

    // 4. Update Fuel Stock Testing
    @Test(priority = 4, dependsOnMethods = "viewStock")
    public void updateStock() throws InterruptedException {
        pump.updateStock();
        String stock = pump.viewPetrolStock();
        Assert.assertEquals(stockNumber(stock), 6000);
        System.out.println("Updated Stock: " + stock);
        System.out.println("\nUpdate Stock Test Passed");
    }

    // 5. Fuel Sale Testing
    @Test(priority = 5, dependsOnMethods = "updateStock")
    public void fuelSale() throws InterruptedException {
        String bill = pump.fuelSale("10");
        Assert.assertTrue(bill.contains("1,050.00"));
        System.out.println(bill);
        pump.openPage("navStock");
        String stock = pump.viewPetrolStock();
        Assert.assertEquals(stockNumber(stock), 5990);
        System.out.println("Remaining Stock: " + stock);
        System.out.println("\nFuel Sale Test Passed");
    }

    // 6. Fuel Purchase Testing
    @Test(priority = 6, dependsOnMethods = "fuelSale")
    public void fuelPurchase() throws InterruptedException {
        String purchase = pump.fuelPurchase();
        Assert.assertTrue(purchase.contains("ABC Supplier"));
        Assert.assertTrue(purchase.contains("9,000.00"));
        System.out.println(purchase);
        pump.openPage("navStock");
        String stock = pump.viewDieselStock();
        Assert.assertEquals(stockNumber(stock), initialDieselStock + 100);
        System.out.println("Updated Diesel Stock: " + stock);
        System.out.println("\nFuel Purchase Test Passed");
    }

    // 7. CREATE Expense Testing
    @Test(priority = 7, dependsOnMethods = "fuelPurchase")
    public void createExpense() throws InterruptedException {
        String message = pump.addExpense();
        Assert.assertEquals(message, "Expense added successfully!");
        String expense = pump.readExpense();
        Assert.assertTrue(expense.contains("Staff Food"));
        Assert.assertTrue(expense.contains("500.00"));
        System.out.println(message);
        System.out.println("\nCreate Expense Test Passed");
    }

    // 8. READ Expense Testing
    @Test(priority = 8, dependsOnMethods = "createExpense")
    public void readExpense() throws InterruptedException {
        String expense = pump.readExpense();
        Assert.assertTrue(expense.contains("Staff Food"));
        Assert.assertTrue(expense.contains("500.00"));
        Assert.assertTrue(expense.contains("Paid"));
        System.out.println(expense);
        System.out.println("\nRead Expense Test Passed");
    }

    // 9. UPDATE Expense Testing
    @Test(priority = 9, dependsOnMethods = "readExpense")
    public void updateExpense() throws InterruptedException {
        String expense = pump.updateExpense();
        Assert.assertTrue(expense.contains("800.00"));
        System.out.println(expense);
        System.out.println("\nUpdate Expense Test Passed");
    }

    // 10. DELETE Expense Testing
    @Test(priority = 10, dependsOnMethods = "updateExpense")
    public void deleteExpense() throws InterruptedException {
        boolean result = pump.deleteExpense();
        Assert.assertTrue(result);
        System.out.println("Expense Deleted Successfully");
        System.out.println("\nDelete Expense Test Passed");
    }

    // 11. Transaction History Testing
    @Test(priority = 11, dependsOnMethods = "deleteExpense")
    public void transactionHistory() throws InterruptedException {
        String bill = pump.fuelSale("5");
        Assert.assertTrue(bill.contains("525.00"));
        String history = pump.transactionHistory();
        Assert.assertTrue(history.contains("Petrol"));
        Assert.assertTrue(history.contains("1,050.00"));
        Assert.assertTrue(history.contains("525.00"));
        System.out.println(history);
        pump.openPage("navStock");
        Assert.assertEquals(stockNumber(pump.viewPetrolStock()), 5985);
        System.out.println("\nTransaction History Test Passed");
    }

    // 12. Daily Report Testing
    @Test(priority = 12, dependsOnMethods = "transactionHistory")
    public void dailyReport() throws InterruptedException {
        String title = pump.dailyReport();
        Assert.assertEquals(title, "Daily Sales Report");
        System.out.println("\nDaily Report Test Passed");
    }

    // 13. Navigation and Browser Management Testing
    @Test(priority = 13, dependsOnMethods = "dailyReport")
    public void navigation() throws InterruptedException {
        pump.openPage("navSale");
        pump.openPage("navExpense");
        String back = pump.back();
        Assert.assertTrue(back.endsWith("#sale"));
        System.out.println("Back URL: " + back);
        String forward = pump.forward();
        Assert.assertTrue(forward.endsWith("#expense"));
        System.out.println("Forward URL: " + forward);
        String refresh = pump.refresh();
        Assert.assertTrue(refresh.endsWith("#expense"));
        System.out.println("Refresh URL: " + refresh);
        pump.manageBrowser();
        System.out.println("\nNavigation Test Passed");
    }

    // 14. Keyboard Login, Logout and Data Persistence Testing
    @Test(priority = 14, dependsOnMethods = "navigation")
    public void logout() throws InterruptedException {
        if (pump.loginStatus()) {
            Assert.assertTrue(pump.logout());
        }
        pump.keyboardLogin();
        Assert.assertTrue(pump.loginStatus());
        pump.openPage("navStock");
        String petrol = pump.viewPetrolStock();
        String diesel = pump.viewDieselStock();
        Assert.assertEquals(stockNumber(petrol), 5985);
        Assert.assertEquals(stockNumber(diesel), initialDieselStock + 100);
        System.out.println("\n----- FINAL SAVED DATA -----");
        System.out.println("Final Petrol Stock: " + petrol);
        System.out.println("Final Diesel Stock: " + diesel);
        System.out.println("Data Retained Successfully");
        boolean result = pump.logout();
        Assert.assertTrue(result);
        System.out.println("\nLogout Test Passed");
    }

    // Close Browser After All Tests
    @AfterClass(alwaysRun = true)
    public void closeBrowser() throws InterruptedException {
        if (pump != null) {
            pump.closeWebsite();
        }
    }
}
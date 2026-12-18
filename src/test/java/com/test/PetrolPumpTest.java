
package com.test;

import com.main.PetrolPumpp;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class PetrolPumpTest {

    private PetrolPumpp pump;
    private int initialDieselStock;

    // Open Browser
    @BeforeClass
    public void setup() throws InterruptedException {
        pump = new PetrolPumpp();
        pump.openWebsite();

        if (pump.loginStatus()) {
            pump.logout();
        }
    }

    // Convert Stock Text into Number
    public int stockNumber(String stock) {
        return Integer.parseInt(stock.replaceAll("[^0-9]", ""));
    }

    // 1. Invalid Login
    @Test(priority = 1)
    public void invalidLogin() throws InterruptedException {
        pump.login("wrong", "1111");

        String message = pump.loginMessage();

        Assert.assertTrue(message.contains("Invalid Login"));
        Assert.assertFalse(pump.loginStatus());

        System.out.println(message);
        System.out.println("\nInvalid Login Test Passed\n");
    }

    // 2. Valid Login
    @Test(priority = 2)
    public void validLogin() throws InterruptedException {
        pump.login("admin", "1234");

        Assert.assertTrue(pump.loginStatus());

        System.out.println("\nValid Login Test Passed\n");
        Thread.sleep(2000);
    }

    // 3. View Fuel Stock
    @Test(priority = 3, dependsOnMethods = "validLogin")    // if valid login then only administrater can view fuel stock else not
    public void viewStock() throws InterruptedException {
        pump.openPage("navStock");

        String petrol = pump.viewPetrolStock();
        String diesel = pump.viewDieselStock();

        initialDieselStock = stockNumber(diesel);

        Assert.assertTrue(stockNumber(petrol) >= 0);
        Assert.assertTrue(initialDieselStock >= 0);

        System.out.println("Petrol Stock: " + petrol);
        System.out.println("Diesel Stock: " + diesel);
        System.out.println("\nView Stock Test Passed\n");
    }

    // 4. Update Fuel Stock
    @Test(priority = 4, dependsOnMethods = "viewStock")
    public void updateStock() throws InterruptedException {
        pump.updateStock();

        String stock = pump.viewPetrolStock();

        Assert.assertEquals(stockNumber(stock), 6000);

        System.out.println("Updated Stock: " + stock);
        System.out.println("\nUpdate Stock Test Passed\n");
    }

    // 5. Record Fuel Sale
    @Test(priority = 5, dependsOnMethods = "updateStock")
    public void fuelSale() throws InterruptedException {
        String bill = pump.fuelSale("840");

        Assert.assertTrue(bill.contains("88,200.00"));

        System.out.println(bill);
        Thread.sleep(2000);

        pump.openPage("navStock");

        String stock = pump.viewPetrolStock();

        Assert.assertEquals(stockNumber(stock), 5160);

        System.out.println("Remaining Stock: " + stock);
        System.out.println("\nFuel Sale Test Passed\n");
    }

    // 6. Add Fuel Purchase
    @Test(priority = 6, dependsOnMethods = "viewStock")
    public void fuelPurchase() throws InterruptedException {
        String purchase = pump.fuelPurchase();

        Assert.assertTrue(purchase.contains("ABC Supplier"));
        Assert.assertTrue(purchase.contains("90,000.00"));

        System.out.println(purchase);

        pump.openPage("navStock");

        String stock = pump.viewDieselStock();

        Assert.assertEquals(stockNumber(stock), initialDieselStock + 1000);

        System.out.println("Updated Diesel Stock: " + stock);
        System.out.println("\nFuel Purchase Test Passed\n");
    }

    // 7. CREATE Expense
    @Test(priority = 7, dependsOnMethods = "fuelPurchase")
    public void createExpense() throws InterruptedException {
        String message = pump.addExpense();

        Assert.assertEquals(message, "Expense added successfully!");

        System.out.println(message);
        System.out.println("\nCreate Expense Test Passed\n");
    }

    // 8. READ Expense
    @Test(priority = 8, dependsOnMethods = "createExpense")
    public void readExpense() throws InterruptedException {
        String expense = pump.readExpense();

        Assert.assertTrue(expense.contains("Staff Food"));
        Assert.assertTrue(expense.contains("500.00"));
        Assert.assertTrue(expense.contains("Paid"));

        System.out.println(expense);
        System.out.println("\nRead Expense Test Passed\n");
    }

    // 9. UPDATE Expense
    @Test(priority = 9, dependsOnMethods = "readExpense")
    public void updateExpense() throws InterruptedException {
        String expense = pump.updateExpense();

        Assert.assertTrue(expense.contains("800.00"));

        System.out.println(expense);
        System.out.println("\nUpdate Expense Test Passed\n");
    }

    // 10. DELETE Expense
    @Test(priority = 10, dependsOnMethods = "updateExpense")
    public void deleteExpense() throws InterruptedException {
        Assert.assertTrue(pump.deleteExpense());

        System.out.println("Expense Deleted Successfully");
        System.out.println("\nDelete Expense Test Passed\n");
    }

    // 11. Transaction History
    @Test(priority = 11, dependsOnMethods = "deleteExpense")
    public void transactionHistory() throws InterruptedException {
        String bill = pump.fuelSale("5");

        Assert.assertTrue(bill.contains("525.00"));

        String history = pump.transactionHistory();

        Assert.assertTrue(history.contains("Petrol"));
        Assert.assertTrue(history.contains("88,200.00"));
        Assert.assertTrue(history.contains("525.00"));

        System.out.println(history);

        pump.openPage("navStock");

        Assert.assertEquals(stockNumber(pump.viewPetrolStock()), 5155);

        System.out.println("\nTransaction History Test Passed\n");
    }

    // 12. Daily Sales Report
    @Test(priority = 12, dependsOnMethods = "transactionHistory")
    public void dailyReport() throws InterruptedException {
        Assert.assertEquals(pump.dailyReport(), "Daily Sales Report");

        System.out.println("\nDaily Report Test Passed\n");
    }

    // 13. Browser Navigation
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

        System.out.println("\nNavigation Test Passed\n");
    }

    // 14. Logout Testing
    @Test(priority = 14)
    public void logout() throws InterruptedException {
        Assert.assertTrue(pump.logout());
        System.out.println("\nLogout Test Passed\n");
    }

    // Close Browser
    @AfterClass(alwaysRun = true)
    public void closeBrowser() throws InterruptedException {
        if (pump != null) {
            pump.closeWebsite();
        }
    }
}

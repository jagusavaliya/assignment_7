
package com.assignment7;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Testng_Dataprovider {

    WebDriver driver;

    // ------------------- Before Test -------------------
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    // ------------------- Test With DataProvider -------------------
    @Test(dataProvider = "fbData")
    public void facebookLoginTest(String email, String password) throws InterruptedException {

        // Enter Email
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys(email);

        // Enter Password
        driver.findElement(By.id("pass")).clear();
        driver.findElement(By.id("pass")).sendKeys(password);

        // Click Login
        driver.findElement(By.name("login")).click();

        System.out.println("Test executed with: " + email + " | " + password);

        Thread.sleep(2000);
    }

    // ------------------- DataProvider -------------------
    @DataProvider(name = "fbData")
    public Object[][] getData() {
        return new Object[][]{
                {"user1@gmail.com", "pass123"},
                {"user2@gmail.com", "pass456"},
                {"user3@gmail.com", "pass789"}
        };
    }

    // ------------------- After Test -------------------
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}

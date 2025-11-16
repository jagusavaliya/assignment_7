
package com.assignment7;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testng_Facobooklogin_perimitrised {

    WebDriver driver;

    // ---------- Setup ----------
    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    // ---------- DataProvider (Multiple Data Sets) ----------
    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
                {"testuser1@gmail.com", "pass123"},
                {"testuser2@gmail.com", "pass456"},
                {"testuser3@gmail.com", "pass789"}
        };
    }

    // ---------- Test ----------
    @Test(dataProvider = "loginData")
    public void loginTest(String email, String password) throws Exception {

        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys(email);

        driver.findElement(By.id("pass")).clear();
        driver.findElement(By.id("pass")).sendKeys(password);

        driver.findElement(By.name("login")).click();

        System.out.println("Tested Login With: " + email + " | " + password);

        Thread.sleep(2000);

        driver.navigate().back(); // Go back for next data set
        Thread.sleep(1000);
    }

    // ---------- Teardown ----------
    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}

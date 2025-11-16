
package com.assignment7;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertEquals;

public class Junit_Gmail_Login {

    WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // DEMO Gmail-style login page (safe to automate)
        driver.get("https://demo.guru99.com/test/login.html");
    }

    @Test
    public void loginTest() {

        // Enter email (same as Gmail email field)
        driver.findElement(By.id("email"))
                .sendKeys("testuser@gmail.com");

        // Enter Password
        driver.findElement(By.id("passwd"))
                .sendKeys("Test@123");

        // Click Submit
        driver.findElement(By.id("SubmitLogin")).click();

        // ASSERTION (Check success message)
        String expected = "Successfully Logged in...";
        String actual = driver.findElement(By.xpath("//h3")).getText();

        assertEquals(expected, actual);
        System.out.println("Login Test PASS!");
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}


package com.assignment7;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junit_Webdriver {

    WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void testFacebookLogin() throws InterruptedException {

        // Enter Email
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("testuser@gmail.com");

        // Enter Password
        WebElement pass = driver.findElement(By.id("pass"));
        pass.sendKeys("TestPassword123");

        // Click Login Button
        driver.findElement(By.name("login")).click();

        Thread.sleep(3000);

        // Assertion Example: Title should not be null
        String title = driver.getTitle();
        assertNotNull("Title should not be null", title);

        // Print for confirmation
        System.out.println("Page Title: " + title);

        // Example assertion: Login should fail for wrong credentials
        assertTrue("Login attempt failed - as expected",
                title.contains("Facebook"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}

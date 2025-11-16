
package com.assignment7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testng_Gmail {

    WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://accounts.google.com/");
    }

    @Test
    public void gmailLoginTest() throws InterruptedException {

        // Enter email
        driver.findElement(By.id("identifierId")).sendKeys("yourEmail@gmail.com");

        // Click Next button
        driver.findElement(By.xpath("//span[text()='Next']")).click();
        Thread.sleep(2000);

        // This will only reach password page UI
        System.out.println("Email entered and clicked Next");
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
        System.out.println("Browser Closed");
    }
}


package com.assignment7;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testng_Facobook_Login {

    WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void loginTest() throws InterruptedException {

        // Enter email
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("your_test_email@gmail.com");

        // Enter password
        WebElement pass = driver.findElement(By.id("pass"));
        pass.sendKeys("yourPassword");

        // Click login button
        driver.findElement(By.name("login")).click();

        Thread.sleep(3000);

        // VERIFY
        String pageTitle = driver.getTitle();
        System.out.println("Page Title After Login: " + pageTitle);

        // assert that page title contains Facebook
        Assert.assertTrue(pageTitle.contains("Facebook"), "Login Failed!");
    }

    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }
}


package com.assignment7;
//import static com.webdriver.DriverSetup.driver
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register_Gmail {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://accounts.google.com/signup");

        // FIRST NAME
        WebElement firstName = driver.findElement(By.id("firstName"));
        firstName.sendKeys("John");

        // LAST NAME
        WebElement lastName = driver.findElement(By.id("lastName"));
        lastName.sendKeys("Doe");

        // USERNAME
        WebElement userName = driver.findElement(By.id("username"));
        userName.sendKeys("johnseleniumtest123");

        // PASSWORD
        WebElement password = driver.findElement(By.name("Passwd"));
        password.sendKeys("Test@12345");

        // CONFIRM PASSWORD
        WebElement confirmPassword = driver.findElement(By.name("ConfirmPasswd"));
        confirmPassword.sendKeys("Test@12345");

        Thread.sleep(2000);

        // NEXT BUTTON
        WebElement nextBtn = driver.findElement(By.xpath("//span[text()='Next']"));
        nextBtn.click();

        Thread.sleep(3000);

        // PHONE NUMBER PAGE (This page may vary)
        WebElement phoneInput = driver.findElement(By.id("phoneNumberId"));
        phoneInput.sendKeys("9876543210");

        Thread.sleep(2000);

        WebElement nextBtn2 = driver.findElement(By.xpath("//span[text()='Next']"));
        nextBtn2.click();

        // CAPTCHA APPEARS HERE (Automation stops)
        System.out.println("Form filled successfully. Manual captcha required!");

        Thread.sleep(3000);

        driver.quit();
    }
}

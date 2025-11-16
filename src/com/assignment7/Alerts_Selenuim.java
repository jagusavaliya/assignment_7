
package com.assignment7;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts_Selenuim {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Alerts.html");

        // -------------------------------------------
        // 1. ALERT WITH OK
        // -------------------------------------------
        driver.findElement(By.xpath("//button[contains(text(),'click the button to display an  alert box:')]")).click();

        Alert alert1 = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert1.getText());
        Thread.sleep(2000);
        alert1.accept(); // Click OK

        // -------------------------------------------
        // 2. ALERT WITH OK & CANCEL
        // -------------------------------------------
        driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]")).click();

        driver.findElement(By.xpath("//button[contains(text(),'click the button to display a confirm box')]")).click();

        Alert alert2 = driver.switchTo().alert();
        System.out.println("Confirm Alert Text: " + alert2.getText());
        Thread.sleep(2000);
        alert2.dismiss(); // Click Cancel

        // -------------------------------------------
        // 3. ALERT WITH TEXTBOX (PROMPT ALERT)
        // -------------------------------------------
        driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]")).click();

        driver.findElement(By.xpath("//button[contains(text(),'click the button to demonstrate the prompt box')]")).click();

        Alert alert3 = driver.switchTo().alert();
        System.out.println("Prompt Alert: " + alert3.getText());
        alert3.sendKeys("Hello Selenium");
        Thread.sleep(2000);
        alert3.accept(); // Click OK

        Thread.sleep(2000);
        driver.quit();
    }
}	
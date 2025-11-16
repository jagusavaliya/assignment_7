
package com.assignment7;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_Event {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");

        // Locate Email field
        WebElement email = driver.findElement(By.id("email"));

        Actions act = new Actions(driver);

        // Type some text
        email.sendKeys("HELLO");

        Thread.sleep(1000);

        // CTRL + A (Select All)
        act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        Thread.sleep(1000);

        // CTRL + C (Copy)
        act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
        Thread.sleep(1000);

        // TAB to move to Password field
        act.sendKeys(Keys.TAB).perform();
        Thread.sleep(1000);

        // CTRL + V (Paste)
        act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();

        Thread.sleep(3000);

        driver.quit();
    }
}

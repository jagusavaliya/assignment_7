
package com.assignment7;
//import static com.webdriver.DriverSetup.driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Register.html");

        // Create Actions class object
        Actions act = new Actions(driver);

        // Hover on "Widgets" menu
        WebElement widgets = driver.findElement(By.xpath("//a[contains(text(),'Widgets')]"));
        act.moveToElement(widgets).perform();
        Thread.sleep(2000);

        // Hover on "Autocomplete" option under Widgets
        WebElement autoComplete = driver.findElement(By.xpath("//a[contains(text(),'AutoComplete')]"));
        act.moveToElement(autoComplete).perform();
        Thread.sleep(2000);

        // Click on AutoComplete
        autoComplete.click();
        
        

        Thread.sleep(3000);
        driver.quit();
    }
}

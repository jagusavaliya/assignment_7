
package com.assignment7;
//	import static com.webdriver.DriverSetup.driver;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Radio_Button {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Register.html");

        // Locate all radio buttons (Male / Female)
        List<WebElement> radioButtons = driver.findElements(By.xpath("//input[@type='radio']"));

        System.out.println("Total Radio Buttons Found: " + radioButtons.size());

        // Loop and click each radio button
        for (WebElement rb : radioButtons) {

            if (rb.isDisplayed() && rb.isEnabled()) {

                rb.click();        // Click radio button
                System.out.println("Selected: " + rb.getAttribute("value"));

                Thread.sleep(2000); // Wait to see change
            }
        }

        driver.quit();
    }
}

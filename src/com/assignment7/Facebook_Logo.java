
package com.assignment7;
//import static com.webdriver.DriverSetup.driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

	public class Facebook_Logo {

	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // Open Facebook login / identify page
	        driver.get("https://www.facebook.com/login/identify");

	        // Locate the Facebook logo using XPath
	        WebElement fbLogo = driver.findElement(
	                By.xpath("//img[contains(@alt,'Facebook')]")
	        );

	        // Verify displayed
	        if (fbLogo.isDisplayed()) {
	            System.out.println("Facebook logo found and displayed!");
	        } else {
	            System.out.println("Facebook logo NOT found!");
	        }

	        driver.quit();
	    }
	}

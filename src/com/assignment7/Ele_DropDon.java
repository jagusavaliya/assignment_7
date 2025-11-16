package com.assignment7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Ele_DropDon {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.edge.driver", "D:\\Jagu\\msedgedriver.exe");
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
    driver.get("https://demo.guru99.com/test/newtours/register.php");
    Thread.sleep(2000);
    WebElement ele1=driver.findElement(By.name("country"));
    
    Select s1=new Select(ele1);
    for (int i = 0; i < 50; i++) {
    	  s1.selectByIndex(i);
    	    Thread.sleep(1000);
	}
  
}
}
